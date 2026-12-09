package com.example.gpsapp

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import org.osmdroid.views.MapView

class MapActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MapUtils.initConfig()
        setContentView(R.layout.activity_map)

        MapUtils.setup(findViewById<MapView>(R.id.map))
        findViewById<Button>(R.id.exitMap).setOnClickListener { finish() }
    }
}