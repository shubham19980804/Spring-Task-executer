package com.lib.utils;

import com.lib.model.Task;

@FunctionalInterface
public interface TaskExecutor {
    void execute(Task task);
}
