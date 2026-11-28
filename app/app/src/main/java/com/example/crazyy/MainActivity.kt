package com.example.crazyy

import android.app.ActivityManager
import android.content.Context
import android.media.MediaPlayer
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var mediaPlayer: MediaPlayer? = null
    private lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        webView = WebView(this)
        webView.settings.javaScriptEnabled = true
        webView.settings.allowFileAccess = true
        webView.webViewClient = WebViewClient()

        webView.addJavascriptInterface(object {
            @android.webkit.JavascriptInterface
            fun unlockApp() {
                runOnUiThread {
                    mediaPlayer?.stop()
                    stopLockTask()
                    finish()
                }
            }
        }, "AndroidBridge")

        // Загружаем HTML из твоего репозитория
        webView.loadUrl("https://raw.githubusercontent.com/trejdsejda-dot/crazyy/main/index1.html")
        setContentView(webView)

        startLockTask()
    }
}