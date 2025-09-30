package trial.com.authapp

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "user_prefs")

class UserPreferences(private val context: Context) {
    companion object {
        private val FIRST = stringPreferencesKey("first")
        private val LAST = stringPreferencesKey("last")
        private val DOB = stringPreferencesKey("dob")
        private val EMAIL = stringPreferencesKey("email")
        private val PASSWORD = stringPreferencesKey("password")
    }

    suspend fun saveUser(user: User) {
        context.dataStore.edit { prefs ->
            prefs[FIRST] = user.firstName
            prefs[LAST] = user.lastName
            prefs[DOB] = user.dob
            prefs[EMAIL] = user.email
            prefs[PASSWORD] = user.password
        }
    }

    suspend fun getUser(): User? {
        val prefs = context.dataStore.data.first()
        val email = prefs[EMAIL] ?: return null
        return User(
            prefs[FIRST] ?: "",
            prefs[LAST] ?: "",
            prefs[DOB] ?: "",
            email,
            prefs[PASSWORD] ?: ""
        )
    }
}