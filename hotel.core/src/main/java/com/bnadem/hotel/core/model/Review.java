package com.bnadem.hotel.core.model;

public class Review {
    public enum Type { REVIEW, COMPLAINT }
    private final int id;
    private final String username;
    private final String content;
    private final Type type;
    private String response;

    public Review(int id, String username, String content, Type type) {
        this.id = id;
        this.username = username;
        this.content = content;
        this.type = type;
    }

    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getContent() { return content; }
    public Type getType() { return type; }
    public String getResponse() { return response; }
    public void setResponse(String response) { this.response = response; }
}
