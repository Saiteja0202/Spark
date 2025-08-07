package com.spark.jarvis.model;

/**
 * Model class for chat messages in SPARK Jarvis
 */
public class ChatMessage {
    
    public enum MessageType {
        USER, JARVIS
    }
    
    private String text;
    private MessageType type;
    private String timestamp;
    
    public ChatMessage(String text, MessageType type, String timestamp) {
        this.text = text;
        this.type = type;
        this.timestamp = timestamp;
    }
    
    public String getText() {
        return text;
    }
    
    public void setText(String text) {
        this.text = text;
    }
    
    public MessageType getType() {
        return type;
    }
    
    public void setType(MessageType type) {
        this.type = type;
    }
    
    public String getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
} 