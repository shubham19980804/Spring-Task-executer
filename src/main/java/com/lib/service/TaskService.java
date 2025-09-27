package com.lib.service;


import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lib.model.Task;
import com.lib.repository.TaskRepository;


@Service  
public class TaskService {
	//@Autowired
	//private Task task;
	@Autowired
	private TaskRepository taskRepository;
	Set<Task> tasks=new HashSet<>();
    private final ExecutorService executorService = Executors.newFixedThreadPool(2);

    public void processTasks() {
        tasks.forEach(task -> executorService.submit(() -> {
            //logger.info("Processing task: " + task.getName());
            System.out.println("thread is executed by   : "+Thread.currentThread().getName());
            try {
                Thread.sleep(1000); // Simulate processing time
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }));
    }
    
    public  Set<Task> addTasks(Task task) {
    	//Set<Task> tasks=new ArraySet();
    	
    //	Long taskno=task.getId() ;
    	
    	if(tasks.stream().noneMatch(t-> t.getId().equals(task.getId()))) { 
    		tasks.add(task);
    		taskRepository.save(task);
    		System.out.println("tasks added successfully" +task.toString());//"tasks added successfully";
    	} 
    	else {
    		System.out.println("tasks are already available" +task.getId());
    	}
    	//System.out.println("tasks added successfully" +task.getId());//"tasks added successfully";
    	return  new HashSet<>(tasks);
    }

    public Set<Task> filterAndSortTasks() {
        //tasks.add((Task) t);
    	return tasks.stream()
                .filter(task -> task.getPriority() <= 3)
                .sorted(Comparator.comparing(Task::getId))
                .collect(Collectors.toSet());
    }

    public void shutdownExecutor() {
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(1, TimeUnit.MINUTES)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
        }
    }
}
