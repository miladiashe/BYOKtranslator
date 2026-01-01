package com.example.byoktranslator.data.local.datastore

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SecureApiKeyStorage @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val masterKey: MasterKey by lazy {
        MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()
    }

    private val encryptedPrefs: SharedPreferences by lazy {
        EncryptedSharedPreferences.create(
            context,
            FILE_NAME,
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }

    fun saveApiKey(provider: String, apiKey: String) {
        encryptedPrefs.edit().putString(provider, apiKey).apply()
    }

    fun getApiKey(provider: String): String? {
        return encryptedPrefs.getString(provider, null)
    }

    fun removeApiKey(provider: String) {
        encryptedPrefs.edit().remove(provider).apply()
    }

    fun hasApiKey(provider: String): Boolean {
        return encryptedPrefs.contains(provider)
    }

    fun getAllProviders(): Set<String> {
        return encryptedPrefs.all.keys
    }

    fun clear() {
        encryptedPrefs.edit().clear().apply()
    }

    companion object {
        private const val FILE_NAME = "secure_api_keys"
    }
}
