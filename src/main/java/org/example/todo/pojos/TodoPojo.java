package org.example.todo.pojos;

public class TodoPojo {
    private String title;

    public TodoPojo(String title){
        this.title = title;
    }

    public String getTitle(){
        return this.title;
    }

    public void setTitle(String title){
        this.title = title;
    }
}
