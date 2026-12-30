package com.example.SpringTodo.Controller;

import com.example.SpringTodo.TodoDtos.CreateTodoDto;
import com.example.SpringTodo.Service.TodoService;
import com.example.SpringTodo.TodoDtos.UpdateTodoDto;
import com.example.SpringTodo.schema.Todo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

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

    //create a todo
    @PostMapping
    public Todo createTodo(@RequestBody CreateTodoDto createTodoDto){   //@RequestBody do work of data serialization means convert/map json data into java object
        return todoService.createTodo(createTodoDto);
    }

    @PutMapping("/{id}")
     public Todo updateTodo(@PathVariable Integer id, @RequestBody UpdateTodoDto updateTodoDto){
        return todoService.updateTodo(id,updateTodoDto);
    }

    @DeleteMapping("/{id}")
    public Todo deleteById(@PathVariable Integer id){
        return todoService.deleteById(id);
    }

}
