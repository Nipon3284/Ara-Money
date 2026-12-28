package com.aramoney.app.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.RemoteViews
import com.aramoney.app.MainActivity
import com.aramoney.app.R
import com.aramoney.app.di.WidgetEntryPoint
import com.aramoney.app.util.CurrencyFormatter
import dagger.hilt.android.EntryPointAccessors
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.ZoneId

/**
 * Logika murni evaluasi data widget (terpisah agar mudah di-unit test).
 */
object WidgetDataResolver {
    fun resolveDayName(dayOfWeek: DayOfWeek): String = when (dayOfWeek) {
        DayOfWeek.MONDAY -> "Senin"
        DayOfWeek.TUESDAY -> "Selasa"
        DayOfWeek.WEDNESDAY -> "Rabu"
        DayOfWeek.THURSDAY -> "Kamis"
        DayOfWeek.FRIDAY -> "Jumat"
        DayOfWeek.SATURDAY -> "Sabtu"
        DayOfWeek.SUNDAY -> "Minggu"
    }

    fun isOverBudget(todayExpense: Double, dailyTarget: Double): Boolean {
        val effectiveTarget = if (dailyTarget > 0.0) dailyTarget else 30_000.0
        return todayExpense > effectiveTarget
    }
}

/**
 * Helper untuk memperbarui seluruh widget 'Jajan Hari Ini' di homescreen secara asynchronous.
 */
object DailyExpenseWidgetUpdater {

    private const val TAG = "AraMoneyWidget"
    private val scope = CoroutineScope(Dispatchers.IO)
    // Serialisasi update agar data lama tidak menimpa data terbaru saat mutasi beruntun
    private val updateMutex = Mutex()

    fun updateAllWidgets(context: Context, targetWidgetIds: IntArray? = null) {
        val appContext = context.applicationContext
        val appWidgetManager = AppWidgetManager.getInstance(appContext) ?: return
        val appWidgetIds = if (targetWidgetIds != null && targetWidgetIds.isNotEmpty()) {
            targetWidgetIds
        } else {
            val componentName = ComponentName(appContext, DailyExpenseWidgetProvider::class.java)
            appWidgetManager.getAppWidgetIds(componentName)
        }

        if (appWidgetIds == null || appWidgetIds.isEmpty()) return

        scope.launch {
            updateMutex.withLock {
            try {
                val today = LocalDate.now()
                val zone = ZoneId.systemDefault()
                val startOfDay = today.atStartOfDay(zone).toInstant().toEpochMilli()
                val endOfDay = today.atTime(23, 59, 59, 999_000_000).atZone(zone).toInstant().toEpochMilli()

                var todayExpense = 0.0
                var dailyTarget = 30_000.0

                try {
                    val entryPoint = EntryPointAccessors.fromApplication(appContext, WidgetEntryPoint::class.java)
                    todayExpense = runCatching {
                        entryPoint.transactionDao().getTotalExpenseBetween(startOfDay, endOfDay).first()
                    }.getOrDefault(0.0)

                    dailyTarget = runCatching {
                        entryPoint.userPreferencesRepository().userPreferences.first().dailyTargetBudget
                    }.getOrDefault(30_000.0)
                } catch (diEx: Exception) {
                    Log.w(TAG, "Fallback data for widget: ${diEx.message}")
                }

                val isOver = WidgetDataResolver.isOverBudget(todayExpense, dailyTarget)
                val dayName = WidgetDataResolver.resolveDayName(today.dayOfWeek)
                val formattedAmount = CurrencyFormatter.formatRupiah(todayExpense)

                val bgResId = if (isOver) {
                    R.drawable.widget_bg_squidward_boring
                } else {
                    R.drawable.widget_bg_spongebob_cheerful
                }

                // Intent untuk aksi "+ Tambah" langsung membuka lembar pencatatan transaksi
                val addIntent = Intent(appContext, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TOP or
                        Intent.FLAG_ACTIVITY_SINGLE_TOP
                    putExtra(MainActivity.EXTRA_OPEN_ADD_TRANSACTION, true)
                }
                val pendingAddIntent = PendingIntent.getActivity(
                    appContext,
                    1001,
                    addIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )

                // Intent ketika background widget disentuh untuk membuka aplikasi utama
                val openAppIntent = Intent(appContext, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TOP or
                        Intent.FLAG_ACTIVITY_SINGLE_TOP
                }
                val pendingOpenAppIntent = PendingIntent.getActivity(
                    appContext,
                    1002,
                    openAppIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )

                for (appWidgetId in appWidgetIds) {
                    val views = RemoteViews(appContext.packageName, R.layout.widget_daily_expense).apply {
                        setImageViewResource(R.id.iv_widget_bg, bgResId)
                        setTextViewText(R.id.tv_widget_day, dayName)
                        setTextViewText(R.id.tv_widget_subtitle, appContext.getString(R.string.widget_subtitle))
                        setTextViewText(R.id.tv_widget_amount, formattedAmount)
                        setOnClickPendingIntent(R.id.btn_widget_add, pendingAddIntent)
                        setOnClickPendingIntent(R.id.widget_root, pendingOpenAppIntent)
                    }
                    appWidgetManager.updateAppWidget(appWidgetId, views)
                }
            } catch (e: Exception) {
                Log.e(TAG, "Gagal memperbarui widget: ${e.message}", e)
            }
            }
        }
    }
}
