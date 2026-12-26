package com.aramoney.app.widget

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent

/**
 * AppWidgetProvider untuk widget 'Jajan Hari Ini' SpongeBob & Squidward.
 */
class DailyExpenseWidgetProvider : AppWidgetProvider() {

    companion object {
        const val ACTION_TRIGGER_UPDATE = "com.aramoney.app.ACTION_UPDATE_WIDGET"
    }

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        super.onUpdate(context, appWidgetManager, appWidgetIds)
        DailyExpenseWidgetUpdater.updateAllWidgets(context, appWidgetIds)
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        when (intent.action) {
            ACTION_TRIGGER_UPDATE,
            Intent.ACTION_DATE_CHANGED,
            Intent.ACTION_TIME_CHANGED,
            Intent.ACTION_TIMEZONE_CHANGED -> {
                DailyExpenseWidgetUpdater.updateAllWidgets(context)
            }
        }
    }
}
