package com.electrovote.model;

public class Message {
    private String content;
    private String type; // success, error, info

    public Message(String content, String type) {
        this.content = content;
        this.type = type;
    }

    public String getContent() {
        return content;
    }

    public String getType() {
        return type;
    }
}
