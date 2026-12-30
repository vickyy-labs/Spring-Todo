package com.example.SpringTodo.repository;

import com.example.SpringTodo.TodoDtos.UpdateTodoDto;
import com.example.SpringTodo.schema.Todo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class InmapRepository implements Irepository{

    public Map<String,Todo> todos = new HashMap<>();

    public List<Todo> findAll(){
       return new ArrayList<Todo>(todos.values());
    }

    @Override
    public Todo save(Integer newTodoId, String content) {
        return (Todo) todos.values();
    }

    @Override
    public Todo updateTodo(Integer id, UpdateTodoDto updateTodoDto) {
        return null;
    }

    @Override
    public Todo deleteById(Integer id) {
        return null;
    }


}
