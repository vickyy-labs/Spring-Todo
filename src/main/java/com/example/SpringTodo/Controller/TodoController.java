package com.example.SpringTodo.Controller;

import com.example.SpringTodo.Service.TodoService;
import com.example.SpringTodo.schema.Todo;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/todos")  // this is mapping our api request to this particular rout
@RequiredArgsConstructor
public class TodoController {

    private final TodoService todoService;
    //to getting request
    @GetMapping
    public List<Todo> getAllTodo(){
        return todoService.getAllTodo();
    }
}
