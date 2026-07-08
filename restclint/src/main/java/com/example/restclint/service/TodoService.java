package com.example.restclint.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.restclint.entity.Todo;

@Service
public class TodoService {

    private final RestClient client;

    public TodoService(RestClient client) {
        this.client = client;
    }

    public Todo getTodo(int id) {

        return client.get()
                .uri("/todos/{id}", id)
                .retrieve()
                .body(Todo.class);
    }
}