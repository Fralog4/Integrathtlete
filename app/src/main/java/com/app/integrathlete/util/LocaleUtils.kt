package com.app.integrathlete.util

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import java.util.Locale

/**
 * Utility per gestione cambio lingua runtime
 */
object LocaleUtils {
    
    /**
     * Imposta la lingua dell'applicazione
     * @param context Context dell'applicazione
     * @param languageCode Codice lingua ISO (es. "it", "en")
     */
    fun setLocale(context: Context, languageCode: String) {
        val localeList = LocaleListCompat.forLanguageTags(languageCode)
        AppCompatDelegate.setApplicationLocales(localeList)
    }
    
    /**
     * Ottiene la lingua corrente dell'applicazione
     */
    fun getCurrentLocale(): Locale {
        val locales = AppCompatDelegate.getApplicationLocales()
        return if (locales.isEmpty) {
            Locale.getDefault()
        } else {
            locales[0] ?: Locale.getDefault()
        }
    }
}
