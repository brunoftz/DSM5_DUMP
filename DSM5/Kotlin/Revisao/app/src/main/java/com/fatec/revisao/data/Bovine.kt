package com.fatec.revisao.data

import android.app.people.ConversationStatus

data class Bovine(
    val id: String,
    var name:String,
    var breed:String,
    var healthStatus: HealthStatus,
    var lastVaccinatinDate: String
)
