package com.example.gpsapp

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

import org.osmdroid.events.MapEventsReceiver
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.MapEventsOverlay
import org.osmdroid.views.overlay.Marker

class RegisterActivity : AppCompatActivity() {

    private var selectedPoint: GeoPoint? = null   // 選んだ座標
    private var marker: Marker? = null            // 表示中のマーカー

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MapUtils.initConfig()
        setContentView(R.layout.activity_register)

        val map = findViewById<MapView>(R.id.map)
        MapUtils.setup(map)

        // ここに「タップで地点を選ぶ」処理を足していく
        val receiver = object : MapEventsReceiver {
            override fun singleTapConfirmedHelper(p: GeoPoint): Boolean {
                // タップ位置にマーカーを置いて、座標を保持
                return true
            }
            override fun longPressHelper(p: GeoPoint): Boolean = false
        }
        map.overlays.add(MapEventsOverlay(receiver))
        findViewById<Button>(R.id.exitRegister).setOnClickListener { finish() }
    }
}