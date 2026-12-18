package org.example.todo.controllers;

import org.example.todo.models.Todo;
import org.example.todo.pojos.TodoPojo;
import org.example.todo.services.TodoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping
    public String all(Model model) {
        List<Todo> todos = todoService.all();
        model.addAttribute("todos", todos);
        return "home";
    }

    @GetMapping("add")
    public String add() {
        return "todos/add";
    }

    @PostMapping("add")
    public String create(@ModelAttribute TodoPojo todoPojo) {
        todoService.add(todoPojo.getTitle());
        return "redirect:/todos";
    }

    @GetMapping("edit/{id}")
    public String getMethodName(@PathVariable Long id, Model model) {
        Todo todo = todoService.get(id);
        model.addAttribute("todo", todo);
        return "todos/edit";
    }

    @PostMapping("edit/{id}")
    public String postMethodName(@PathVariable Long id, @RequestParam String title) {
        todoService.modify(id, title);
        return "redirect:/todos";
    }

    @GetMapping("drop/{id}")
    public String drop(@PathVariable Long id) {
        todoService.drop(id);
        return "redirect:/todos";
    }

    @GetMapping("toggle/{id}")
    public String toggle(@PathVariable Long id) {
        todoService.toggle(id);
        return "redirect:/todos";
    }

    @GetMapping("filter/{completed}")
    public String fiter(@PathVariable boolean completed, Model model) {
        List<Todo> todos = todoService.filter(completed);
        model.addAttribute("todos", todos);
        return "home";
    }
}
