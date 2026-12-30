package com.example.SpringTodo.Service;

import com.example.SpringTodo.TodoDtos.CreateTodoDto;
import com.example.SpringTodo.TodoDtos.UpdateTodoDto;
import com.example.SpringTodo.repository.Irepository;
import com.example.SpringTodo.schema.Todo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService{
    private final Irepository todoRepository;

    public TodoService(Irepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<Todo> getAllTodo() {
        return todoRepository.findAll();
    }

    public Todo createTodo(CreateTodoDto createTodoDto){
        Integer newTodoId =1;
        List<Todo> todos = todoRepository.findAll();

        if (!todos.isEmpty()){
            Todo lastTodo = todos.get(todos.size()-1);
            newTodoId = lastTodo.getId()+1;
        }
         Todo newTodo = todoRepository.save(newTodoId, createTodoDto.getContent());
           return  newTodo;
    }

    public Todo updateTodo(Integer id, UpdateTodoDto updateTodoDto) {
        List<Todo> todos = todoRepository.findAll();
        if (!todos.stream()
                .anyMatch(todo ->
                        id.equals(todo.getId()))){
            throw new RuntimeException("id not found");
        }
        return todoRepository.updateTodo(id,updateTodoDto);
    }

    public Todo deleteById(Integer id) {
        List<Todo> todos = todoRepository.findAll();
             if (!todos.stream().anyMatch(
                     todo1 -> id.equals(todo1.getId()))){
                 throw new RuntimeException("id not found");
        }

        return todoRepository.deleteById(id);
    }
}

