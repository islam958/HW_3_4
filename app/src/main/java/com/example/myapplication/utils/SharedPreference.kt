import android.content.Context
import android.content.SharedPreferences

class SharedPreference {
    private lateinit var prefs: SharedPreferences

    fun init(context: Context) {
        prefs = context.getSharedPreferences("onBoardPrefs", Context.MODE_PRIVATE)
    }

    var isFirstTime: Boolean
        get() = prefs.getBoolean("isFirstTime", true)
        set(value) = prefs.edit().putBoolean("isFirstTime", value).apply()
}