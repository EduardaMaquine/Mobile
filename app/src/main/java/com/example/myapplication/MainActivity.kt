package com.example.myapplication

import android.app.Activity
import android.os.Bundle
import android.util.Log
import android.widget.Toast
class MainActivity : Activity() {
    private val TAG = "CicloDeVida"
    private var launchCount = 0
    private val KEY_LAUNCH_COUNT = "KEY_LAUNCH_COUNT"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        launchCount = savedInstanceState?.getInt(KEY_LAUNCH_COUNT, 0) ?: 0
        launchCount++
        Toast.makeText(this, "Bem vindo(a) a UNINORTE!", Toast.LENGTH_SHORT).show()
        Toast.makeText(this, "onCreate() #$launchCount", Toast.LENGTH_SHORT).show()
        Log.d(TAG, "onCreate() chamado. launchCount=$launchCount")
    }
    override fun onStart() {
        super.onStart()
        Toast.makeText(this, "onStart() chamado", Toast.LENGTH_SHORT).show()
        Log.d(TAG, "onStart()")
    }
    override fun onResume() {
        super.onResume()
        Toast.makeText(this, "onResume() chamado", Toast.LENGTH_SHORT).show()

        Log.d(TAG, "onResume()")
    }
    override fun onPause() {
        Toast.makeText(this, "onPause() chamado — app saindo da frente", Toast.LENGTH_SHORT).show()
        Log.d(TAG, "onPause()")
        super.onPause()
    }
    override fun onStop() {
        Toast.makeText(this, "onStop() chamado — app ficou invisível", Toast.LENGTH_SHORT).show()
        Log.d(TAG, "onStop()")
        super.onStop()
    }
    override fun onRestart() {
        Toast.makeText(this, "onRestart() chamado — voltando ao app", Toast.LENGTH_SHORT).show()
        Log.d(TAG, "onRestart()")
        super.onRestart()
    }
    override fun onDestroy() {
        Toast.makeText(this, "onDestroy() chamado — Activity será destruída", Toast.LENGTH_SHORT).show()
        Log.d(TAG, "onDestroy()")
        super.onDestroy()
    }
    override fun onUserInteraction() {
        Toast.makeText(this, "onUserInteraction() — usuário interagiu", Toast.LENGTH_SHORT).show()
        Log.d(TAG, "onUserInteraction()")
        super.onUserInteraction()
    }
    override fun onWindowFocusChanged(hasFocus: Boolean) {
        val msg = if (hasFocus) "Ganhou foco de janela" else "Perdeu foco de janela"
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        Log.d(TAG, "onWindowFocusChanged($hasFocus)")
        super.onWindowFocusChanged(hasFocus)
    }
    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt(KEY_LAUNCH_COUNT, launchCount)
        Log.d(TAG, "onSaveInstanceState(): salvando launchCount=$launchCount")
        super.onSaveInstanceState(outState)
    }
}