package com.example.myandroidapp

import android.content.Context
import android.graphics.Color
import android.hardmare.Sensor
import android.hardmare.SensorEvent
import android.hardmare.SensorEventListener
import android.hardmare.SensorManager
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
import android.appcompat.app.AppCompatActivity
import kotlin.math.abs
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(), SensorEventListener {
    private lateinit var sensorManager : SensorManager
    private var gyroscope : Sensor? = null
    private lateinit var textStatus : TextView
    private lateinit var textValues : TextView
    private lateinit var marker : View
    private lateinit var arena : FrameLayout
    private var offsetX = 0f
    private var offsetY = 0f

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
        textValues = TextView(this).apply{

        textValues = TextView(this).apply {
            text = "X: 0.00 | Y: 0.00 | Z: 0.00 рад/с"
            textSize = 16f
            setTextColor(color.LTGRAY)
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }
        val infoPanel = LinearLayout(this).apply{

        val infoPanel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 32, 24, 24)
            addView(textStatus)
            addView(textValues)
        }
        marker = View(this).apply{

        marker = View(this).apply {
            setBackgroundColor(Color.parseColor("#448AFF"))
            LayoutParams = FrameLayout.LayoutParams(90, 90, Gravity.CENTER)
            layoutParams = FrameLayout.LayoutParams(90, 90, Gravity.CENTER)
        }
        arena = FrameLayout(this).apply{
            LayoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0,1f)
            addView(market)

        arena = FrameLayout(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
            addView(marker)
        }
        val rootLayout = LinearLayout(this).apply{

        val rootLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackroundColor(Color.parseColor("#121212"))
            setBackgroundColor(Color.parseColor("#121212"))
            addView(infoPanel)
            addView(arena)
        }

        setContentView(rootLayout)
    }
    override  fun onResume(){

    override fun onResume() {
        super.onResume()
        gyroscope?.let{
        gyroscope?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
        }
    }
    override fun onSensorChanged(event: SensorEvent?){

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event == null || event.sensor.type != Sensor.TYPE_GYROSCOPE) return

        val rx = event.values[0]
        val ry = event.values[1]
        val rz = event.values[2]
        textValues.text =  String.format(
            "X: %.2f | Y: %.2f | Z: %.2f рад/с"

        textValues.text = String.format(
            "X: %.2f | Y: %.2f | Z: %.2f рад/с",
            rx, ry, rz
        )
    }


    
  
    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        // не используется
    }
}
