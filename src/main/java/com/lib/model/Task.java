package com.lib.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Task implements Comparable<Task> {
	@Id
     private Long id;
    private String name;
    private int priority;
    private LocalDate duedate;
    
    public Task() {
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public LocalDate getDuedate() {
        return duedate;
    }

    public void setDuedate(LocalDate duedate) {
        this.duedate = duedate;
    }
    public Task(Long id, String name, int priority, LocalDate duedate) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.duedate = duedate;
    }

    @Override
    public int compareTo(Task o) {
        return Long.compare(this.id, o.id);
    } 
        @Override
        public String toString() {
        	{ return "Task{id=" + id + ", name='" + name + "', priority=" + priority + ", dueDate=" + duedate + "}";
        }
    }
}
