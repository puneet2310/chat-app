package com.chat_app.app.service

import chat.ChatMessage
import chat.ChatServiceGrpc
import com.chat_app.app.repository.ChatRepository
import com.chat_app.app.entity.ChatEntity
import io.grpc.stub.StreamObserver
import org.springframework.grpc.server.service.GrpcService
import java.util.concurrent.ConcurrentHashMap

@GrpcService
class ChatServiceImpl(private val repo: ChatRepository) : ChatServiceGrpc.ChatServiceImplBase() {

    private val activeUsers = ConcurrentHashMap<String, StreamObserver<ChatMessage>>()

    override fun chatStream(responseObserver: StreamObserver<ChatMessage>): StreamObserver<ChatMessage> {
        return object : StreamObserver<ChatMessage> {
            private var currentUser: String? = null

            override fun onNext(msg: ChatMessage) {
                // Register user on first message
                if (currentUser == null) {
                    currentUser = msg.sender
                    activeUsers[currentUser!!] = responseObserver
                    println("User connected: $currentUser")
                }

                if (msg.message == "JOIN") return

                // Save to DB
                repo.save(ChatEntity(
                    sender = msg.sender,
                    receiver = msg.receiver,
                    message = msg.message,
                    timestamp = msg.timestamp
                ))

                // Route message to receiver
                activeUsers[msg.receiver]?.onNext(msg)
            }

            override fun onError(t: Throwable) {
                cleanup()
            }

            override fun onCompleted() {
                cleanup()
                responseObserver.onCompleted()
            }

            private fun cleanup() {
                currentUser?.let {
                    activeUsers.remove(it)
                    println("User disconnected: $it")
                }
            }
        }
    }
}