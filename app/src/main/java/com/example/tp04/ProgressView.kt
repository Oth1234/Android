package com.example.tp04

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

class ProgressView(context: Context, attrs: AttributeSet?) : View(context, attrs) {
    private val stroke = 12f * resources.displayMetrics.density
    private val track = context.getColor(R.color.progress_track)
    private val arc = context.getColor(R.color.progress_arc)
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        strokeWidth = stroke
        textAlign = Paint.Align.CENTER
        textSize = resources.getDimension(R.dimen.progress_text)
    }
    private var label = ""

    var progression = 0
        set(value) {
            field = value.coerceIn(0, 100)
            label = resources.getString(R.string.pourcentage, field)
            contentDescription = resources.getString(R.string.description_progression, field)
            invalidate()
        }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val cx = width / 2f
        val cy = height / 2f
        val radius = (minOf(cx, cy) - stroke).coerceAtLeast(0f)

        paint.style = Paint.Style.STROKE
        paint.color = track
        canvas.drawCircle(cx, cy, radius, paint)
        paint.color = arc
        canvas.drawArc(
            cx - radius, cy - radius, cx + radius, cy + radius,
            -90f, 360f * progression / 100f, false, paint
        )

        paint.style = Paint.Style.FILL
        val baseline = cy - (paint.ascent() + paint.descent()) / 2f
        canvas.drawText(label, cx, baseline, paint)
    }
}
