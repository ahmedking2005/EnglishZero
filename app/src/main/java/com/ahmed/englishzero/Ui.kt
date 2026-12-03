package com.ahmed.englishzero

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

/**
 * iPhone structural-glass UI kit (permanent theme): glow background,
 * frosted cards (opaque 0.92+ no-blur fallback surfaces with hairline
 * stroke + top highlight), capsule buttons, large-title headers.
 * Views are built in code; layout direction is RTL (Arabic-first UI),
 * English learning content is forced LTR where needed.
 */
object Ui {
    val BLUE = Color.rgb(0, 122, 255)
    val GREEN = Color.rgb(52, 199, 89)
    val RED = Color.rgb(255, 59, 48)
    val ORANGE = Color.rgb(255, 149, 0)
    val TEXT = Color.rgb(26, 26, 46)
    val MUTED = Color.rgb(110, 110, 130)
    val CARD = Color.argb(242, 255, 255, 255) // 0.95 opaque — no-blur fallback surface
    val CHIP = Color.argb(235, 240, 244, 255)

    fun dp(ctx: Context, v: Int): Int = (v * ctx.resources.displayMetrics.density).toInt()

    fun glowBackground(): GradientDrawable = GradientDrawable(
        GradientDrawable.Orientation.TL_BR,
        intArrayOf(Color.rgb(219, 234, 254), Color.rgb(243, 232, 255), Color.rgb(209, 250, 229))
    )

    fun glassCard(ctx: Context, radiusDp: Int = 20): GradientDrawable = GradientDrawable().apply {
        setColor(CARD)
        cornerRadius = dp(ctx, radiusDp).toFloat()
        setStroke(dp(ctx, 1), Color.argb(70, 255, 255, 255))
    }

    fun chipBg(ctx: Context, color: Int = CHIP): GradientDrawable = GradientDrawable().apply {
        setColor(color)
        cornerRadius = dp(ctx, 999).toFloat()
        setStroke(dp(ctx, 1), Color.argb(60, 255, 255, 255))
    }

    fun btnBg(ctx: Context, color: Int): GradientDrawable = GradientDrawable().apply {
        setColor(color)
        cornerRadius = dp(ctx, 14).toFloat()
    }

    fun text(ctx: Context, s: String, sizeSp: Float, color: Int = TEXT, bold: Boolean = false): TextView =
        TextView(ctx).apply {
            text = s
            textSize = sizeSp
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
            setLineSpacing(0f, 1.25f)
        }

    fun largeTitle(ctx: Context, s: String): TextView = text(ctx, s, 30f, TEXT, true).apply {
        setPadding(0, dp(ctx, 8), 0, dp(ctx, 4))
    }

    fun sectionTitle(ctx: Context, s: String): TextView = text(ctx, s, 19f, TEXT, true).apply {
        setPadding(0, dp(ctx, 14), 0, dp(ctx, 6))
    }

    /** English (LTR) text view — learning content must not be mirrored. */
    fun enText(ctx: Context, s: String, sizeSp: Float, color: Int = TEXT, bold: Boolean = false): TextView =
        text(ctx, s, sizeSp, color, bold).apply {
            layoutDirection = View.LAYOUT_DIRECTION_LTR
            textDirection = View.TEXT_DIRECTION_LTR
            gravity = Gravity.START
        }

    fun card(ctx: Context, padDp: Int = 16): LinearLayout = LinearLayout(ctx).apply {
        orientation = LinearLayout.VERTICAL
        background = glassCard(ctx)
        setPadding(dp(ctx, padDp), dp(ctx, padDp), dp(ctx, padDp), dp(ctx, padDp))
        val lp = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)
        lp.setMargins(0, 0, 0, dp(ctx, 12))
        layoutParams = lp
        elevation = dp(ctx, 2).toFloat()
    }

    fun primaryButton(ctx: Context, label: String, color: Int = BLUE, onClick: () -> Unit): Button =
        Button(ctx).apply {
            text = label
            textSize = 16f
            setTextColor(Color.WHITE)
            setTypeface(typeface, Typeface.BOLD)
            background = btnBg(ctx, color)
            isAllCaps = false
            stateListAnimator = null
            val lp = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, dp(ctx, 52))
            lp.setMargins(0, dp(ctx, 6), 0, dp(ctx, 6))
            layoutParams = lp
            setOnClickListener {
                animate().scaleX(0.97f).scaleY(0.97f).setDuration(70).withEndAction {
                    animate().scaleX(1f).scaleY(1f).setDuration(120).start()
                }.start()
                onClick()
            }
        }

    fun chipButton(ctx: Context, label: String, onClick: () -> Unit): Button =
        Button(ctx).apply {
            text = label
            textSize = 15f
            setTextColor(TEXT)
            background = chipBg(ctx)
            isAllCaps = false
            stateListAnimator = null
            val lp = LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, dp(ctx, 46))
            lp.setMargins(dp(ctx, 4), dp(ctx, 4), dp(ctx, 4), dp(ctx, 4))
            layoutParams = lp
            setOnClickListener { onClick() }
        }

    fun progressBar(ctx: Context, percent: Int, color: Int = BLUE): View {
        val track = LinearLayout(ctx).apply {
            orientation = LinearLayout.HORIZONTAL
            background = chipBg(ctx, Color.argb(255, 229, 229, 234))
            layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, dp(ctx, 10)).apply {
                setMargins(0, dp(ctx, 6), 0, dp(ctx, 6))
            }
        }
        val fill = View(ctx).apply {
            background = chipBg(ctx, color)
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT)
        }
        track.addView(fill)
        track.post {
            val w = (track.width * percent.coerceIn(0, 100)) / 100
            fill.layoutParams = (fill.layoutParams as LinearLayout.LayoutParams).apply { width = w }
            fill.requestLayout()
        }
        return track
    }

    fun pageScroll(ctx: Context, content: LinearLayout): android.widget.ScrollView =
        android.widget.ScrollView(ctx).apply {
            addView(content)
            setPadding(0, 0, 0, dp(ctx, 110)) // content scrolls under the floating glass bar
            clipToPadding = false
        }

    fun pageColumn(ctx: Context): LinearLayout = LinearLayout(ctx).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(ctx, 18), dp(ctx, 14), dp(ctx, 18), dp(ctx, 18))
        layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)
    }
}
