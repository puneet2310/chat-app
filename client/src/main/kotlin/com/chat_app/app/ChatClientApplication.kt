package com.chat_app.app

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.ApplicationContext

@SpringBootApplication
class ChatClientApplication // empty class, just serves the entry mark point for SpringBoot.

fun main(args: Array<String>) {
	val context = runApplication<ChatClientApplication>(*args) // context stores the retruned ApplicationContext(Spring's bean container) of the Spring's Ioc Container.

	val client = context.getBean(ChatClient::class.java) // from the context, get the Bean(created, managed and configured by the Spring's Ioc container) of ChatClient class.

	print("Enter username (alice/bob): ")
	val username = readlnOrNull() ?: "alice"

	client.start(username) //  begins the grpc connection
}