package org.example.model;

import java.time.Instant;
import java.util.Objects;

public class Message {
    private final String id;
    private final java.time.Instant timestamp;
    private String content;
    private final User from;
    private final User to;
    private Boolean delivered;
    private Boolean read;

    public Message(String id, java.time.Instant timestamp, String content, User from, User to) {
        this.id = Objects.requireNonNull(id);
        this.timestamp = Objects.requireNonNull(timestamp);
        this.content = Objects.requireNonNull(content);
        this.from = Objects.requireNonNull(from);
        this.to = Objects.requireNonNull(to);
        this.delivered = false;
        this.read = false;
    }

    public void log() {
        System.out.println(
                timestamp + " | " +
                from.getUsername() + " -> " + to.getUsername() +
                ": " + content +
                " (delivered=" + delivered + ", read=" + read + ")"
        );
    }

    public void markDelivered() {
        this.delivered = true;
    }

    public void markRead() {
        this.read = true;
    }
 // <--------- Getters ------------> //
    public String getId() { return id; }
    public Instant getTimestamp() { return timestamp; }
    public String getContent() { return content; }
    public User getFrom() { return from; }
    public User getTo() { return to; }
    public boolean isDelivered() { return delivered; }
    public boolean isRead() { return read; }
}
