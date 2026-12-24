package com.dragony.sutakibi.data

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat

/** App-wide look and language: theme mode, accent color and the language picked in settings. */
object AppPrefs {
    private const val PREFS = "app_prefs"

    /** system, light, dark, black (AMOLED) and white. */
    val modes = listOf("system", "light", "dark", "black", "white")

    /** "" follows the phone. */
    val languages = listOf("", "tr", "en")

    private fun p(ctx: Context) = ctx.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun themeMode(ctx: Context): String = p(ctx).getString("mode", "system").let { if (it in modes) it!! else "system" }
    fun setThemeMode(ctx: Context, mode: String) {
        p(ctx).edit().putString("mode", if (mode in modes) mode else "system").apply()
        applyNightMode(ctx)
    }

    fun accent(ctx: Context): String = p(ctx).getString("accent", "ocean") ?: "ocean"
    fun setAccent(ctx: Context, id: String) = p(ctx).edit().putString("accent", id).apply()

    fun language(ctx: Context): String = p(ctx).getString("lang", "").let { if (it in languages) it!! else "" }
    fun setLanguage(ctx: Context, tag: String) {
        val t = if (tag in languages) tag else ""
        p(ctx).edit().putString("lang", t).apply()
        AppCompatDelegate.setApplicationLocales(
            if (t.isBlank()) LocaleListCompat.getEmptyLocaleList() else LocaleListCompat.forLanguageTags(t),
        )
    }

    /** Changes whenever anything that affects how screens look changes. */
    fun stamp(ctx: Context): String = themeMode(ctx) + "|" + accent(ctx) + "|" + language(ctx)

    fun applyNightMode(ctx: Context) {
        AppCompatDelegate.setDefaultNightMode(
            when (themeMode(ctx)) {
                "light", "white" -> AppCompatDelegate.MODE_NIGHT_NO
                "dark", "black" -> AppCompatDelegate.MODE_NIGHT_YES
                else -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
            },
        )
    }

    /** Restores the saved language after an update or on Android 12 and older. */
    fun applyLanguage(ctx: Context) {
        val t = language(ctx)
        if (t.isNotBlank() && AppCompatDelegate.getApplicationLocales().isEmpty) {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(t))
        }
    }
}
