package com.example.todo_api;

public class TodoRequest {
    private String title;

    public TodoRequest(String title){
        this.title = title;
    }
    public String getTitle(){
        return title;
    }
}
