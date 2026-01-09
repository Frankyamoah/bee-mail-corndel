package org.example.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class App {
    private final List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    public User findUser(String userId) {
        for (User user : users) {
            if (user.getId().equals(userId)) {
                return user;
            }
        }
        return null;
    }

    public void deliverMessage(String senderId, String recipientId, String content) {
        User sender = findUser(senderId);
        User recipient = findUser(recipientId);

        if (sender == null || recipient == null) {
            System.out.println("User not found, sender=" + senderId + " recipient=" + recipientId);
            return;
        }

        String messageId = "msg-" + System.currentTimeMillis();

        Message msg = new Message(
                messageId,
                Instant.now(),
                content,
                sender,
                recipient
        );
        recipient.receiveMessage(msg);
        msg.markDelivered();
    }


}
