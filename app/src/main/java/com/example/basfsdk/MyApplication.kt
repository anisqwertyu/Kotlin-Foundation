package com.example.basfsdk

import android.app.Application
import android.util.Log
import android.widget.Toast
import com.example.sdk.SdkConfig
import com.example.sdk.SimpleSdk

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        // ✅ Skip health check for instant init
        val config = SdkConfig(
            baseUrl = "https://jsonplaceholder.typicode.com",
            apiKey = null,
            healthCheckPath = null   // skip health check
        )


        SimpleSdk.instance.init(this, config) { result ->
            if (result.isSuccess) {
                Log.d("MyApp", "✅ SDK initialized OK")
                Toast.makeText(this, "✅ SDK initialized", Toast.LENGTH_SHORT).show()
            } else {
                Log.e("MyApp", "❌ SDK init failed", result.exceptionOrNull())
                Toast.makeText(this, "❌ SDK init failed: ${result.exceptionOrNull()?.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}
