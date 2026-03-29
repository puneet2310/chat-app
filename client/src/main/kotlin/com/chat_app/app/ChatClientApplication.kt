package com.chat_app.app

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.ApplicationContext

@SpringBootApplication
class ChatClientApplication

fun main(args: Array<String>) {
	val context = runApplication<ChatClientApplication>(*args)

	val client = context.getBean(ChatClient::class.java)

	print("Enter username (alice/bob): ")
	val username = readlnOrNull() ?: "alice"

	client.start(username)
}