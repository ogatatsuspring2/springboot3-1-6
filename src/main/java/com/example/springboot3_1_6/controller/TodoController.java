package com.example.springboot3_1_6.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.springboot3_1_6.entity.Todo;
import com.example.springboot3_1_6.repository.TodoRepository;

@Controller
public class TodoController {
  
  
  
  private final TodoRepository todoRepository;
  
  
  
  public TodoController( TodoRepository todoRepository ) {
    this.todoRepository = todoRepository;
  }
  
  
  
  @GetMapping( "/todo" )
  public String showTodoList( Model model ) {
    List<Todo> todoList = todoRepository.findAll();
    model.addAttribute( "todoList", todoList );
    return "todoList";
  }
  
  

}
