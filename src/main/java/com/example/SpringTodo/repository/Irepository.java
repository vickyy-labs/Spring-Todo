package com.example.SpringTodo.repository;

import com.example.SpringTodo.TodoDtos.UpdateTodoDto;
import com.example.SpringTodo.schema.Todo;

import java.util.List;

public interface Irepository {
  public List<Todo> findAll();

    Todo save(Integer newTodoId, String content);

    Todo updateTodo(Integer id, UpdateTodoDto updateTodoDto);

    Todo deleteById(Integer id);
}
