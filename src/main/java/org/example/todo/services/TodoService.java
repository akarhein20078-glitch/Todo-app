package org.example.todo.services;

import org.example.todo.models.Todo;
import org.example.todo.repositories.TodoRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TodoService {

    private final TodoRepo todoRepo;
    public TodoService(TodoRepo todoRepo){
        this.todoRepo = todoRepo;
    }

    public List<Todo> all(){
        List<Todo> todos = todoRepo.findAll();
        return todos;
    }

    public void add(String title){
        Todo todo = new Todo();
        todo.setTitle(title);
        todo.setCompleted(false);
        todoRepo.save(todo);
    }

    public Todo get(Long id){
        Todo todo = todoRepo.findById(id).orElse(null);
        return todo;
    }

    public void modify(Long id, String title){
        Todo todo = todoRepo.findById(id).orElse(null);
        if(todo != null){
            todo.setTitle(title);
            todoRepo.save(todo);
        }
    }

    public void toggle(Long id){
        Todo todo = todoRepo.findById(id).orElse(null);
        if(todo != null){
            todo.setCompleted(!todo.isCompleted());
            todoRepo.save(todo);
        }
    }

    public List<Todo> filter(boolean completed){
        List<Todo> tds = new ArrayList<>();
        List<Todo> todos = todoRepo.findAll();
        for (Todo todo : todos){
            if(todo.isCompleted() == completed){
                tds.add(todo);
            }
        }
        return tds;
    }

    public void drop(Long id){
        todoRepo.deleteById(id);
    }
}
