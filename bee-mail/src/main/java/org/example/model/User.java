package org.example.model;

import java.util.List;

public class User {
    private final String id;
    private final String username;
    private List<Message> inbox;
    private final App app;


    public User(String id, App app, String username) {
        this.id = id;
        this.username = username;
        this.app = app;
    }

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public void sendMessage (String recipientId, String content) {
        app.deliverMessage(this.id, recipientId, content);
    }

    public void receiveMessage(Message message) {
        inbox.add(message);
    }

    public void readMessage(int index) {
        if (index < 0 || index >= inbox.size()) {
            System.out.println("Invalid message index " + index);
            return;
        }
        Message msg = inbox.get(index);
        msg.markRead();
        msg.log();
    }

    public int inboxSize() {
        return inbox.size();
    }
}
