package com.example.todo_api;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TodoService {
    private List<Todo> todos = new ArrayList<>();
    private int nextId = 4;

    public TodoService() {
        todos.add(new Todo(1, "ASD", true));
        todos.add(new Todo(2, "SSD", true));
        todos.add(new Todo(3, "DEWW", false));
    }

    public List<Todo> getAll() {
        return todos;
    }

    public Optional<Todo> getById(int id) {
        return todos.stream().filter(todo -> (todo.getId() == id)).findFirst();
    }

    public Todo create(TodoRequest request) {
        Todo newTodo = new Todo(nextId++, request.getTitle(), false);
        todos.add(newTodo);
        return newTodo;
    }
    public Optional<Todo> update(int id, TodoRequest request){
        Optional<Todo>  found=  todos.stream().filter(todo -> (todo.getId() == id)).findFirst();
        found.ifPresent(todo -> todo.setTitle(request.getTitle()));
        return found;
    }
    public boolean delete(int id){
        return todos.removeIf(todo -> todo.getId() == id);
    }

}
