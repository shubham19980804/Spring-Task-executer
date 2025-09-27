package com.lib.utils;

import java.util.Comparator;

import com.lib.model.Task;

public class TaskDueDateComparator implements Comparator<Task> {
    @Override
    public int compare(Task t1, Task t2) {
        return t1.getId().compareTo(t2.getId());
    }
}
