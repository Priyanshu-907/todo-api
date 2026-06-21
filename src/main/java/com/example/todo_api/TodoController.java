package com.example.todo_api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static org.springframework.http.ResponseEntity.notFound;

@RestController
@RequestMapping("/todos")
public class TodoController {
private final TodoService todoService;
    // constructor inject TodoService
    public TodoController(TodoService todoService){
        this.todoService=todoService;
    }

    // GET /todos → getAll()
    @GetMapping
    public List<Todo> getAll(){
        return todoService.getAll();
    }

    // GET /todos/{id} → getById() → 200 or 404
    @GetMapping("/{id}")
    public ResponseEntity<Todo>  getById(@PathVariable int id){
        return todoService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(notFound().build());
    }

    // POST /todos → create() → 201 Created
    @PostMapping
    public ResponseEntity<Todo> create(@RequestBody TodoRequest request){
      return  ResponseEntity.status(201).body(todoService.create(request));
    }
    // PUT /todos/{id} → update() → 200 or 404
    @PutMapping("/{id}")
    public ResponseEntity<Todo> update(@PathVariable int id, @RequestBody TodoRequest request){
       return todoService.update(id,request)
               .map(ResponseEntity::ok)
                .orElse(notFound().build());
    }
    // DELETE /todos/{id} → delete() → 204 or 404
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id){
       boolean deleted = todoService.delete(id);
       return deleted ? ResponseEntity.noContent().build()
               : ResponseEntity.notFound().build();
    }
}
