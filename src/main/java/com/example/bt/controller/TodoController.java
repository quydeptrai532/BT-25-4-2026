package com.example.bt.controller;

import com.example.bt.model.Todo;
import com.example.bt.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class TodoController {
    @Autowired
    private TodoService todoService;
    @GetMapping("/")
    public String showTodoList(Model model) {
        model.addAttribute("todos", todoService.getAllTodos());
        return "index";
    }
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("todo", new Todo());
        return "form";
    }
    @PostMapping("/save")
    public String saveTodo(@Valid @ModelAttribute("todo") Todo todo,
                           BindingResult bindingResult,
                           Model model) {
        if (bindingResult.hasErrors()) {
            return "form";
        }
        todoService.saveTodo(todo);
        return "redirect:/";
    }
}