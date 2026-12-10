package com.example.gpsapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import org.osmdroid.events.MapEventsReceiver
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.MapEventsOverlay
import org.osmdroid.views.overlay.Marker

class RegisterActivity : AppCompatActivity() {

    private var selectedPoint: GeoPoint? = null
    private var marker: Marker? = null

    private fun toast(msg: String) = Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MapUtils.initConfig()
        setContentView(R.layout.activity_register)

        val map = findViewById<MapView>(R.id.map)
        MapUtils.setup(map)

        val receiver = object : MapEventsReceiver {
            override fun singleTapConfirmedHelper(p: GeoPoint): Boolean {
                // 前のマーカーを消す
                marker?.let { map.overlays.remove(it) }

                // 新しいマーカーを置く
                val newMarker = Marker(map).apply {
                    position = p
                    setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                }
                map.overlays.add(newMarker)
                map.invalidate()

                marker = newMarker
                selectedPoint = p
                return true
            }
            override fun longPressHelper(p: GeoPoint): Boolean = false
        }
        map.overlays.add(MapEventsOverlay(receiver))

        findViewById<Button>(R.id.exitRegister).setOnClickListener { finish() }

        findViewById<Button>(R.id.saveButton).setOnClickListener {
            val point = selectedPoint
            val name = findViewById<EditText>(R.id.nameInput).text.toString().trim()
            val radius = findViewById<EditText>(R.id.radiusInput).text.toString().toIntOrNull()

            when {
                point == null -> toast("地図をタップして場所を選んでください")
                name.isEmpty() -> toast("名前を入力してください")
                radius == null || radius <= 0 -> toast("半径を正しく入力してください")
                else -> lifecycleScope.launch {
                    AppDatabase.get(this@RegisterActivity).placeDao()
                        .insert(Place(name = name, latitude = point.latitude, longitude = point.longitude, radius = radius))
                    toast("登録しました")
                    finish()
                }
            }
        }
    }
}