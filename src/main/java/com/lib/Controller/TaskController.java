package com.lib.Controller;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lib.model.Task;
import com.lib.service.TaskService;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/process")
    public ResponseEntity<String> processTasks() {
       // Set<Task> tasks = generateSampleTasks();
        taskService.processTasks();
      //  System.out.println("thread is executed by   : "+Thread.currentThread().getName());
        return ResponseEntity.ok("Tasks processing started");
    }
    
    @PostMapping("/addTask")
    public ResponseEntity<String> addTask(@RequestBody Task t ){
    	System.out.println("Received date string: " + t.getDuedate() );
    	 taskService.addTasks(t);
		return ResponseEntity.status(HttpStatus.CREATED).body("task is added successfully");
   // .orElse(ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE)).build();
    }

    @GetMapping("/filter-sort")
    public ResponseEntity<Set<Task>> filterAndSortTasks() {
       // Set<Task> tasks = generateSampleTasks();
        //tasks.forEach(taskService::addTasks);
        
        Set<Task> filteredTasks = taskService.filterAndSortTasks();
        return ResponseEntity.ok(filteredTasks);
    }
/*
    private Set<Task> generateSampleTasks() {
        return 
        		HashSet.(
            new Task(1L, "Task A", 1, LocalDate.of(2024, 12, 20)),
            new Task(2L, "Task B", 3, LocalDate.of(2024, 12, 18)),
            new Task(3L, "Task C", 5, LocalDate.of(2024, 12, 25))
            //new Task(taskService.tasks)
        );*/
    }

