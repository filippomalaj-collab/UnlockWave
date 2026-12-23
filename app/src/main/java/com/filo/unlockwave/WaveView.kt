package com.filo.unlockwave

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RadialGradient
import android.graphics.Shader
import android.view.View
import android.view.animation.DecelerateInterpolator
import kotlin.math.hypot

class WaveView(ctx: Context) : View(ctx) {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 14f
    }
    private var progress = 0f

    fun start(onEnd: () -> Unit) {
        ValueAnimator.ofFloat(0f, 1f).apply {
            duration = 1400
            interpolator = DecelerateInterpolator()
            addUpdateListener { progress = it.animatedValue as Float; invalidate() }
            addListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) { onEnd() }
            })
            start()
        }
    }

    override fun onDraw(c: Canvas) {
        val cx = width / 2f
        val cy = height.toFloat()
        val maxR = hypot(width.toFloat(), height.toFloat())
        for (i in 0..2) {
            val p = (progress - i * 0.12f).coerceIn(0f, 1f)
            if (p <= 0f) continue
            paint.alpha = ((1f - p) * 160).toInt()
            paint.shader = RadialGradient(
                cx, cy, (maxR * p).coerceAtLeast(1f),
                intArrayOf(0x00FFFFFF, 0xFF8AB4F8.toInt(), 0xFFC58AF9.toInt()),
                null, Shader.TileMode.CLAMP
            )
            c.drawCircle(cx, cy, maxR * p, paint)
        }
    }
}
