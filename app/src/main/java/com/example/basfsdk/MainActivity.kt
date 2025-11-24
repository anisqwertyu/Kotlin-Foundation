package com.example.basfsdk

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.sdk.SimpleSdk   // Import SDK

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnGet: Button = findViewById(R.id.btnGet)
        val btnPost: Button = findViewById(R.id.btnPost)
        val tvResult: TextView = findViewById(R.id.tvResult)

        // ✅ Use stable test endpoints
        btnGet.setOnClickListener {
            SimpleSdk.instance.get("/posts/1") { result ->
                runOnUiThread {
                    tvResult.text = result.fold(
                        onSuccess = { it },
                        onFailure = { "GET failed: ${it.message}" }
                    )
                }
            }
        }

        btnPost.setOnClickListener {
            val json = """{"title":"foo","body":"bar","userId":1}"""
            SimpleSdk.instance.post("/posts", json) { result ->
                runOnUiThread {
                    tvResult.text = result.fold(
                        onSuccess = { it },
                        onFailure = { "POST failed: ${it.message}" }
                    )
                }
            }
        }
    }
}
