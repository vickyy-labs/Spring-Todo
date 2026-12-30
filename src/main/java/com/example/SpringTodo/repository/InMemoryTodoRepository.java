package com.example.SpringTodo.repository;

import com.example.SpringTodo.schema.Todo;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class TodoRepository implements Irepository{
    public List<Todo> todos= new ArrayList<>(Arrays.asList(
           new Todo("1","new oduct"),
           new Todo("2","new oduct")
    ));

   public List<Todo> findAll(){
       return todos;
   }
}
