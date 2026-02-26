package com.todolist.service;

import com.todolist.dto.TodoRequest;
import com.todolist.dto.TodoResponse;
import com.todolist.entity.Todo;
import com.todolist.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TodoService {
    
    private final TodoRepository todoRepository;
    
    public List<TodoResponse> getAllTodos() {
        return todoRepository.findAll()
                .stream()
                .map(TodoResponse::from)
                .collect(Collectors.toList());
    }
    
    public TodoResponse getTodoById(Long id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found with id: " + id));
        return TodoResponse.from(todo);
    }
    
    @Transactional
    public TodoResponse createTodo(TodoRequest request) {
        Todo todo = Todo.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .priority(request.getPriority())
                .status(Todo.Status.TODO)
                .category(request.getCategory())
                .dueDate(request.getDueDate())
                .build();
        return TodoResponse.from(todoRepository.save(todo));
    }
    
    @Transactional
    public TodoResponse updateTodo(Long id, TodoRequest request) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found with id: " + id));
        
        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());
        todo.setPriority(request.getPriority());
        todo.setCategory(request.getCategory());
        todo.setDueDate(request.getDueDate());
        
        return TodoResponse.from(todoRepository.save(todo));
    }
    
    @Transactional
    public TodoResponse updateStatus(Long id, Todo.Status status) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found with id: " + id));
        todo.setStatus(status);
        return TodoResponse.from(todoRepository.save(todo));
    }
    
    @Transactional
    public void deleteTodo(Long id) {
        if (!todoRepository.existsById(id)) {
            throw new RuntimeException("Todo not found with id: " + id);
        }
        todoRepository.deleteById(id);
    }
    
    public List<TodoResponse> getTodosByStatus(Todo.Status status) {
        return todoRepository.findByStatusOrderByPriorityDescCreatedAtDesc(status)
                .stream()
                .map(TodoResponse::from)
                .collect(Collectors.toList());
    }
    
    public List<TodoResponse> getTodosByCategory(String category) {
        return todoRepository.findByCategory(category)
                .stream()
                .map(TodoResponse::from)
                .collect(Collectors.toList());
    }
}
