package com.chat_app.app.entity

import jakarta.persistence.*

@Entity
data class ChatEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,

    var sender: String = "",
    var receiver: String = "",
    var message: String = "",
    var timestamp: Long = 0
)