package com.info.shapearea82

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_main.*
import kotlinx.android.synthetic.main.fragment_rectangle.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        button5.setOnClickListener {
            supportFragmentManager.beginTransaction().replace(R.id.fragment,SquareFragment()).commit()
        }
        button4.setOnClickListener {
            supportFragmentManager.beginTransaction().replace(R.id.fragment,RectangleFragment()).commit()
        }
        button3.setOnClickListener {
            supportFragmentManager.beginTransaction().replace(R.id.fragment,TriangleFragment()).commit()
        }
    }
}