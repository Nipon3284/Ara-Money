package com.aramoney.app.widget

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.DayOfWeek

class WidgetDataResolverTest {

    @Test
    fun resolveDayName_allDaysMatchIndonesianNames() {
        assertEquals("Senin", WidgetDataResolver.resolveDayName(DayOfWeek.MONDAY))
        assertEquals("Selasa", WidgetDataResolver.resolveDayName(DayOfWeek.TUESDAY))
        assertEquals("Rabu", WidgetDataResolver.resolveDayName(DayOfWeek.WEDNESDAY))
        assertEquals("Kamis", WidgetDataResolver.resolveDayName(DayOfWeek.THURSDAY))
        assertEquals("Jumat", WidgetDataResolver.resolveDayName(DayOfWeek.FRIDAY))
        assertEquals("Sabtu", WidgetDataResolver.resolveDayName(DayOfWeek.SATURDAY))
        assertEquals("Minggu", WidgetDataResolver.resolveDayName(DayOfWeek.SUNDAY))
    }

    @Test
    fun isOverBudget_whenExpenseLessThanTarget_returnsFalse() {
        // Belanja Rp 15.000 dengan target Rp 30.000 -> Masih aman (SpongeBob Ceria)
        val isOver = WidgetDataResolver.isOverBudget(todayExpense = 15_000.0, dailyTarget = 30_000.0)
        assertFalse("Harusnya false karena belanja belum melebihi target", isOver)
    }

    @Test
    fun isOverBudget_whenExpenseEqualsTarget_returnsFalse() {
        // Belanja tepat Rp 30.000 dengan target Rp 30.000 -> Masih aman (SpongeBob Ceria)
        val isOver = WidgetDataResolver.isOverBudget(todayExpense = 30_000.0, dailyTarget = 30_000.0)
        assertFalse("Harusnya false karena belanja tepat pada batas target", isOver)
    }

    @Test
    fun isOverBudget_whenExpenseExceedsTarget_returnsTrue() {
        // Belanja Rp 35.000 dengan target Rp 30.000 -> Melebihi target (Squidward Boring)
        val isOver = WidgetDataResolver.isOverBudget(todayExpense = 35_000.0, dailyTarget = 30_000.0)
        assertTrue("Harusnya true karena belanja sudah melebihi target", isOver)
    }

    @Test
    fun isOverBudget_whenTargetIsZero_usesDefaultThirtyThousand() {
        // Target 0 menggunakan default 30.000
        val isNotOver = WidgetDataResolver.isOverBudget(todayExpense = 20_000.0, dailyTarget = 0.0)
        assertFalse("Harusnya false karena 20.000 < 30.000 default", isNotOver)

        val isOver = WidgetDataResolver.isOverBudget(todayExpense = 35_000.0, dailyTarget = 0.0)
        assertTrue("Harusnya true karena 35.000 > 30.000 default", isOver)
    }
}
