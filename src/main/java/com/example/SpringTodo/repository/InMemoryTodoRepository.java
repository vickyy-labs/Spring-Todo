package com.example.SpringTodo.repository;

import com.example.SpringTodo.TodoDtos.UpdateTodoDto;
import com.example.SpringTodo.schema.Todo;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
@Primary
public class InMemoryTodoRepository implements Irepository {
    private List<Todo> todos = new ArrayList<>(Arrays.asList(
            new Todo(1, "new todo"),
            new Todo(2, "second todo")
    ));

    public List<Todo> findAll() {
        return todos;
    }


    @Override
    public Todo save(Integer newTodoId, String content) {
        Todo newTodo = new Todo(newTodoId, content);
        todos.add(newTodo);
        return newTodo;
    }

    @Override
    public Todo updateTodo(Integer id, UpdateTodoDto updateTodoDto) {
        for (Todo todo : todos) {
            if (id.equals(todo.getId())) {
                todo.setContent(updateTodoDto.getContent());
                return todo;
            }
        }
        throw new RuntimeException("no id found");
    }

    @Override
    public Todo deleteById(Integer id) {
        for (Todo todo : todos) {
            if (id.equals(todo.getId())) {
                todos.remove(todo);
                return todo;
            }
        }
        throw new RuntimeException("id not found");
    }
}