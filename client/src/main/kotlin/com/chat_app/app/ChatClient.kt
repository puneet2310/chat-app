package com.chat_app.app

import chat.ChatMessage
import chat.ChatServiceGrpc
import io.grpc.ManagedChannelBuilder
import io.grpc.stub.StreamObserver
import org.springframework.stereotype.Component
import java.util.Scanner

@Component
class ChatClient {

    fun start(username: String) {
        val channel = ManagedChannelBuilder.forAddress("localhost", 9090)
            .usePlaintext()
            .keepAliveWithoutCalls(true) // Keeps the connection from timing out
            .build()

        val asyncStub = ChatServiceGrpc.newStub(channel)
        val receiver = if (username.equals("alice", true)) "bob" else "alice"

        val requestObserver = asyncStub.chatStream(object : StreamObserver<ChatMessage> {
            override fun onNext(msg: ChatMessage) {
                // Only print if the message is from the OTHER person
                if (msg.sender != username) {
                    println("\n[${msg.sender}]: ${msg.message}")
                    print("➤ ")
                }
            }

            override fun onError(t: Throwable) {
                println("\nConnection lost: ${t.message}")
            }

            override fun onCompleted() {
                println("\nChat ended by server.")
            }
        })

        // Initial Join
        requestObserver.onNext(ChatMessage.newBuilder().setSender(username).setMessage("JOIN").build())

        println("Connected as $username. Chatting with $receiver.")
        val scanner = Scanner(System.`in`)

        while (true) {
            print("➤ ")
            val input = scanner.nextLine()

            if (input.lowercase() == "exit") {
                requestObserver.onCompleted()
                break
            }

            val msg = ChatMessage.newBuilder()
                .setSender(username)
                .setReceiver(receiver)
                .setMessage(input)
                .setTimestamp(System.currentTimeMillis())
                .build()

            requestObserver.onNext(msg)

        }
    }
}