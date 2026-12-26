package com.example.wwe2k16launcher

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.graphics.drawable.GradientDrawable

class MainActivity : Activity() {
    private var gameUri: Uri? = null
    private lateinit var status: TextView
    private lateinit var packageInput: EditText

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    private fun rounded(color: Int, radius: Int, stroke: Int = 0): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
            if (stroke != 0) setStroke(dp(1), stroke)
        }
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
        }

    private fun button(label: String, primary: Boolean = false, action: () -> Unit): TextView =
        text(label, 15f, Color.WHITE, true).apply {
            gravity = Gravity.CENTER
            setPadding(dp(16), dp(15), dp(16), dp(15))
            background = rounded(if (primary) Color.rgb(211, 40, 48) else Color.rgb(31, 36, 47), 14,
                if (primary) 0 else Color.rgb(60, 67, 82))
            setOnClickListener { action() }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(9, 11, 16)
        window.navigationBarColor = Color.rgb(9, 11, 16)

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(24), dp(20), dp(20))
            setBackgroundColor(Color.rgb(9, 11, 16))
        }
        val scroll = ScrollView(this).apply { addView(page) }

        page.addView(text("WWE 2K16", 30f, Color.WHITE, true))
        page.addView(text("UNOFFICIAL ANDROID GAME HUB", 10f, Color.rgb(238, 69, 76), true).apply {
            letterSpacing = 0.12f
            setPadding(0, dp(4), 0, dp(22))
        })

        val hero = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(22), dp(18), dp(20))
            background = rounded(Color.rgb(25, 29, 39), 20, Color.rgb(55, 61, 75))
        }
        hero.addView(text("THE SHOW NEVER STOPS", 11f, Color.rgb(245, 91, 97), true))
        hero.addView(text("Your wrestling\\ngameplay hub.", 27f, Color.WHITE, true).apply {
            setPadding(0, dp(9), 0, dp(8))
        })
        hero.addView(text("Select your legally obtained Xbox 360 game dump, then open a compatible emulator.", 13f, Color.rgb(185, 191, 204)))
        page.addView(hero, LinearLayout.LayoutParams(-1, -2))
        page.addView(text("GAME FILE", 12f, Color.rgb(160, 169, 185), true).apply {
            setPadding(0, dp(24), 0, dp(8))
        })
        status = text("No game file selected", 13f, Color.rgb(210, 215, 225))
        status.setPadding(dp(14), dp(14), dp(14), dp(14))
        status.background = rounded(Color.rgb(19, 23, 31), 12)
        page.addView(status)
        page.addView(button("SELECT GAME FILE", true) { chooseGameFile() }.apply {
            setPadding(0, dp(16), 0, dp(16))
        }, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(10) })

        page.addView(text("EMULATOR", 12f, Color.rgb(160, 169, 185), true).apply {
            setPadding(0, dp(24), 0, dp(8))
        })
        packageInput = EditText(this).apply {
            hint = "Emulator package name (optional)"
            setHintTextColor(Color.rgb(112, 120, 136))
            setTextColor(Color.WHITE)
            textSize = 14f
            singleLine = true
            setPadding(dp(14), dp(13), dp(14), dp(13))
            background = rounded(Color.rgb(19, 23, 31), 12, Color.rgb(55, 61, 75))
        }
        page.addView(packageInput)
        page.addView(button("OPEN EMULATOR", false) { openEmulator() }.apply {
            setPadding(0, dp(16), 0, dp(16))
        }, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(10) })

        page.addView(text("DEVICE PROFILE", 12f, Color.rgb(160, 169, 185), true).apply {
            setPadding(0, dp(24), 0, dp(8))
        })
        val profile = text("Vivo Y200 • 6 GB RAM\\nPerformance depends on the exact chipset, GPU drivers and emulator compatibility.", 13f, Color.rgb(190, 197, 210))
        profile.setPadding(dp(14), dp(14), dp(14), dp(14))
        profile.background = rounded(Color.rgb(19, 23, 31), 12)
        page.addView(profile)
        page.addView(text("This is a launcher interface, not an Xbox 360 emulator. It does not include WWE 2K16 game data or bypass game protections.", 11f, Color.rgb(125, 134, 151)).apply {
            setPadding(0, dp(20), 0, 0)
        })

        setContentView(scroll)
    }

    private fun chooseGameFile() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "*/*"
        }
        startActivityForResult(intent, 100)
    }

    @Deprecated("Deprecated by Android API; retained for broad device compatibility")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100 && resultCode == Activity.RESULT_OK) {
            data?.data?.let { uri ->
                gameUri = uri
                try {
                    contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
                } catch (_: Exception) {}
                status.text = "Selected: ${uri.lastPathSegment ?: "Game file"}"
            }
        }
    }

    private fun openEmulator() {
        val pkg = packageInput.text.toString().trim()
        if (pkg.isEmpty()) {
            Toast.makeText(this, "Enter the installed emulator's package name first.", Toast.LENGTH_LONG).show()
            return
        }
        val launch = packageManager.getLaunchIntentForPackage(pkg)
        if (launch == null) {
            Toast.makeText(this, "Emulator app not found. Check its package name.", Toast.LENGTH_LONG).show()
        } else {
            try { startActivity(launch) }
            catch (_: Exception) {
                Toast.makeText(this, "Could not open the emulator.", Toast.LENGTH_LONG).show()
            }
        }
    }
}
