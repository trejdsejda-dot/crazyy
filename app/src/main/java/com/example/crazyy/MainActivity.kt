package com.example.crazyy

import android.app.Activity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {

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
                    stopLockTask()
                    finish()
                }
            }
        }, "AndroidBridge")

        webView.loadUrl("https://raw.githubusercontent.com/trejdsejda-dot/crazyy/main/index1.html")
        setContentView(webView)

        startLockTask()
    }
}