package com.example.SpringTodo.Service;

import com.example.SpringTodo.repository.TodoRepository;
import com.example.SpringTodo.schema.Todo;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoService{
    private final TodoRepository todoRepository;

    public List<Todo> getAllTodo() {
        return todoRepository.findAll();
    }
}
