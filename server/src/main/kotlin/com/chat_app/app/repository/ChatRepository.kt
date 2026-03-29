package com.chat_app.app.repository

import com.chat_app.app.entity.ChatEntity
import org.springframework.data.jpa.repository.JpaRepository

interface ChatRepository : JpaRepository<ChatEntity, Long>