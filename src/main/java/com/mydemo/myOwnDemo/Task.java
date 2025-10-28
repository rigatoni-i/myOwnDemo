package com.mydemo.myOwnDemo;

import jakarta.persistence.*;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;
    private String done;

//    Constructors
    public Task() {}

    public Task(String title, String done) {
        this.title = title;
        this.done = done;
    }

//    getters and setters
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String isDone() {
        return done;
    }

    public void setDone(String done) {
        this.done = done;
    }
}
