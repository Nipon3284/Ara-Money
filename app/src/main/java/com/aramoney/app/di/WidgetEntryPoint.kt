package com.aramoney.app.di

import com.aramoney.app.data.datastore.UserPreferencesRepository
import com.aramoney.app.data.local.dao.TransactionDao
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/**
 * EntryPoint untuk mengakses DAO dan DataStore di luar arsitektur Composable/Activity,
 * khususnya pada Android AppWidgetProvider dan BroadcastReceiver.
 */
@EntryPoint
@InstallIn(SingletonComponent::class)
interface WidgetEntryPoint {
    fun transactionDao(): TransactionDao
    fun userPreferencesRepository(): UserPreferencesRepository
}
