package com.example.sdk

import android.content.Context
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import java.io.IOException
import java.util.concurrent.TimeUnit

data class SdkConfig(
    val baseUrl: String,
    val apiKey: String? = null,
    val healthCheckPath: String? = "/"
)

class SimpleSdk private constructor() {
    private var ctx: Context? = null
    private var cfg: SdkConfig? = null

    private val client: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .build()

    companion object {
        val instance: SimpleSdk by lazy { SimpleSdk() }
    }

    fun init(context: Context, config: SdkConfig, callback: (Result<Unit>) -> Unit) {
        if (cfg != null) {
            callback(Result.success(Unit)) // already initialized
            return
        }
        ctx = context.applicationContext
        if (config.healthCheckPath == null) {
            cfg = config
            callback(Result.success(Unit))
            return
        }

        val url = buildUrl(config.baseUrl, config.healthCheckPath)
        val req = Request.Builder().url(url).get().apply {
            config.apiKey?.let { addHeader("X-Api-Key", it) }
        }.build()

        client.newCall(req).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                callback(Result.failure(e))
            }
            override fun onResponse(call: Call, response: Response) {
                response.use {
                    if (it.isSuccessful) {
                        cfg = config
                        callback(Result.success(Unit))
                    } else {
                        callback(Result.failure(IOException("Init health check failed: ${it.code}")))
                    }
                }
            }
        })
    }

    fun isInitialized(): Boolean = cfg != null

    fun get(path: String, headers: Map<String, String> = emptyMap(), callback: (Result<String>) -> Unit) {
        val c = cfg ?: run { callback(Result.failure(IllegalStateException("SDK not initialized"))); return }
        val url = buildUrl(c.baseUrl, path)
        val builder = Request.Builder().url(url).get()
        c.apiKey?.let { builder.addHeader("X-Api-Key", it) }
        headers.forEach { (k, v) -> builder.addHeader(k, v) }

        client.newCall(builder.build()).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) = callback(Result.failure(e))
            override fun onResponse(call: Call, response: Response) {
                response.use {
                    if (!it.isSuccessful) callback(Result.failure(IOException("HTTP ${it.code}")))
                    else callback(Result.success(it.body?.string() ?: ""))
                }
            }
        })
    }

    fun post(path: String, jsonBody: String, headers: Map<String,String> = emptyMap(), callback: (Result<String>) -> Unit) {
        val c = cfg ?: run { callback(Result.failure(IllegalStateException("SDK not initialized"))); return }
        val url = buildUrl(c.baseUrl, path)
        val body = RequestBody.create("application/json; charset=utf-8".toMediaTypeOrNull(), jsonBody)
        val builder = Request.Builder().url(url).post(body)
        c.apiKey?.let { builder.addHeader("X-Api-Key", it) }
        headers.forEach { (k, v) -> builder.addHeader(k, v) }

        client.newCall(builder.build()).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) = callback(Result.failure(e))
            override fun onResponse(call: Call, response: Response) {
                response.use {
                    if (!it.isSuccessful) callback(Result.failure(IOException("HTTP ${it.code}")))
                    else callback(Result.success(it.body?.string() ?: ""))
                }
            }
        })
    }

    private fun buildUrl(base: String, path: String): String {
        if (path.startsWith("http")) return path
        return base.trimEnd('/') + "/" + path.trimStart('/')
    }
}
