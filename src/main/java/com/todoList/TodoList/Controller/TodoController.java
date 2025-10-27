package com.todoList.TodoList.Controller;

import com.todoList.TodoList.Model.Todo;
import com.todoList.TodoList.Service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/todo")
public class TodoController {
    @Autowired
    private TodoService todoService;

    @PostMapping("/add")
    public ResponseEntity<?> addTodoItems(@RequestBody Todo todo){
        return ResponseEntity.ok(todoService.addTodoItem(todo));
    }

    @GetMapping("/getById/{id}")
    public  ResponseEntity<Todo> getTodoList(@RequestParam Integer id){
        return ResponseEntity.ok(todoService.getTodoById(id));
    }

}
