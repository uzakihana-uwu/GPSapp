package com.example.gpsapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //Map表示ボタン
        findViewById<Button>(R.id.mapButton).setOnClickListener {
            startActivity(Intent(this, MapActivity::class.java))
        }

        //登録ボタン
        findViewById<Button>(R.id.register).setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        //削除ボタン
        //findViewById<Button>(R.id.delete).setOnClickListener {
            //startActivity(Intent(this, DeleteActivity::class.java))
        //}

    }
}