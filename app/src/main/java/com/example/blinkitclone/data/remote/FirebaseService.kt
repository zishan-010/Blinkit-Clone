package com.example.blinkitclone.data.remote

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseService @Inject constructor() {
    fun getWelcomeMessage(): String {
        return "Welcome to Blinkit!"
    }
}