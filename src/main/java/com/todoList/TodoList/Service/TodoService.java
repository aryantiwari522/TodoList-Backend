package com.todoList.TodoList.Service;

import com.todoList.TodoList.Model.Todo;
import com.todoList.TodoList.Repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class TodoService {
    @Autowired
    private TodoRepository todoRepository;

    public Todo addTodoItem(Todo todo) {
        return todoRepository.save(todo);
    }

    public Todo getTodoById(Integer id) {
        return todoRepository.findById(id).orElseThrow(()-> new RuntimeException("Todo not found for "+ id));
    }
}
