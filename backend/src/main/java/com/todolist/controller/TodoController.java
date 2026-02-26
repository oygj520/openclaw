package com.todolist.controller;

import com.todolist.dto.TodoRequest;
import com.todolist.dto.TodoResponse;
import com.todolist.entity.Todo;
import com.todolist.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "*")
public class TodoController {
    
    private final TodoService todoService;
    
    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }
    
    @GetMapping
    public ResponseEntity<List<TodoResponse>> getAllTodos() {
        return ResponseEntity.ok(todoService.getAllTodos());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TodoResponse> getTodoById(@PathVariable Long id) {
        return ResponseEntity.ok(todoService.getTodoById(id));
    }
    
    @PostMapping
    public ResponseEntity<TodoResponse> createTodo(@Valid @RequestBody TodoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(todoService.createTodo(request));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<TodoResponse> updateTodo(@PathVariable Long id, @Valid @RequestBody TodoRequest request) {
        return ResponseEntity.ok(todoService.updateTodo(id, request));
    }
    
    @PatchMapping("/{id}/status")
    public ResponseEntity<TodoResponse> updateStatus(@PathVariable Long id, @RequestParam Todo.Status status) {
        return ResponseEntity.ok(todoService.updateStatus(id, status));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<TodoResponse>> getTodosByStatus(@PathVariable Todo.Status status) {
        return ResponseEntity.ok(todoService.getTodosByStatus(status));
    }
    
    @GetMapping("/category/{category}")
    public ResponseEntity<List<TodoResponse>> getTodosByCategory(@PathVariable String category) {
        return ResponseEntity.ok(todoService.getTodosByCategory(category));
    }
}
