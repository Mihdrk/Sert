package com.example.myandroidapp

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.Paint
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var gyroscope: Sensor? = null

    private lateinit var textStatus: TextView
    private lateinit var textValues: TextView
    private lateinit var marker: View
    private lateinit var arena: FrameLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        gyroscope = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)

        textStatus = TextView(this).apply {
            text = if (gyroscope != null) "Гироскоп работает" else "Гироскопа нет"
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        textValues = TextView(this).apply {
            text = "X: 0.00 | Y: 0.00 | Z: 0.00 рад/с"
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val infoPanel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 32, 24, 24)
            addView(textStatus)
            addView(textValues)
        }

        marker = IconView(this).apply {
            setBackgroundColor(Color.parseColor("#4488FF"))
            layoutParams = FrameLayout.LayoutParams(90, 90, Gravity.CENTER)
        }

        arena = FrameLayout(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
            addView(marker)
        }

        val rootLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#121212"))
            addView(infoPanel)
            addView(arena)
        }

        setContentView(rootLayout)
    }

    // Внутренний класс для отрисовки маркера
    inner class IconView(context: Context) : View(context) {
        private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            style = Paint.Style.FILL
        }

        private val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.DKGRAY
            strokeWidth = 6f
            style = Paint.Style.STROKE
            pathEffect = DashPathEffect(floatArrayOf(25f, 25f), 0f)
        }

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)
            val w = width.toFloat()
            val h = height.toFloat()

            // Пунктирная рамка
            canvas.drawRect(3f, 3f, w - 3f, h - 3f, linePaint)

            // Центральный круг
            canvas.drawCircle(w / 2f, h / 2f, w / 4f, paint)

            // Перекрестие
            canvas.drawLine(w / 2f, 0f, w / 2f, h, linePaint)
            canvas.drawLine(0f, h / 2f, w, h / 2f, linePaint)
        }
    }

    override fun onResume() {
        super.onResume()
        gyroscope?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
        }
    }

    override fun onPause() {
        super.onPause()
        if (::sensorManager.isInitialized) {
            sensorManager.unregisterListener(this)
        }
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event == null || event.sensor.type != Sensor.TYPE_GYROSCOPE) return
        val rx = event.values[0]
        val ry = event.values[1]
        val rz = event.values[2]

        textValues.text = String.format(
            Locale.US,
            "X: %.2f | Y: %.2f | Z: %.2f рад/с",
            rx, ry, rz
        )
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        // не используется
    }
}
