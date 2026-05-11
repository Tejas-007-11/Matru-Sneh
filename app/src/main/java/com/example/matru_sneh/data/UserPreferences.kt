package com.example.matru_sneh.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class UserPreferences(private val context: Context) {
    companion object {
        val NAME = stringPreferencesKey("user_name")
        val PREGNANCY_MONTH = intPreferencesKey("pregnancy_month")
        val NEXT_CHECKUP_DATE = stringPreferencesKey("next_checkup_date")
        val IS_ONBOARDED = booleanPreferencesKey("is_onboarded")
    }

    val userProfile: Flow<UserProfile> = context.dataStore.data.map { preferences ->
        UserProfile(
            name = preferences[NAME] ?: "",
            pregnancyMonth = preferences[PREGNANCY_MONTH] ?: 1,
            nextCheckupDate = preferences[NEXT_CHECKUP_DATE] ?: "",
            isOnboarded = preferences[IS_ONBOARDED] ?: false
        )
    }

    suspend fun saveProfile(name: String, month: Int, checkupDate: String) {
        context.dataStore.edit { preferences ->
            preferences[NAME] = name
            preferences[PREGNANCY_MONTH] = month
            preferences[NEXT_CHECKUP_DATE] = checkupDate
            preferences[IS_ONBOARDED] = true
        }
    }
}

data class UserProfile(
    val name: String,
    val pregnancyMonth: Int,
    val nextCheckupDate: String,
    val isOnboarded: Boolean
)