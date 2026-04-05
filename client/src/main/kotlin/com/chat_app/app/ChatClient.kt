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
        val channel = ManagedChannelBuilder.forAddress("localhost", 9090)   // connect with the grpc server running locally on port 9090
            .usePlaintext()             // disable the SSL/TLS (send the data as a plain text for local dev or testing)
            .keepAliveWithoutCalls(true) // Keeps the connection alive even when no messages are being sent (prevents the timeout)
            .build()                    // finalizes and creates the ManagedChannel object

        val asyncStub = ChatServiceGrpc.newStub(channel) // creates a stub (client side proxy) that send the req to gRPC server over the channel.
        val receiver = if (username.equals("alice", true)) "bob" else "alice"

        val requestObserver = asyncStub.chatStream(object : StreamObserver<ChatMessage> {       // bi-directional stream is opened !!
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


            // these override functions are called by the server !!
        })

        // Initial Join (send the msg on the server !! )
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