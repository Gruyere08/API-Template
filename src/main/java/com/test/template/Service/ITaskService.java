package com.test.template.Service;

import com.test.template.Model.Task;

import java.util.List;

public interface ITaskService {
    List<Task> getAllTasks();

    Task getTaskById(Long id);

    Task saveTask(Task task);

    void deleteTask(Long id);
}
