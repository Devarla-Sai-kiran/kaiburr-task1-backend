package com.example.demo.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Task;
import com.example.demo.model.TaskExecution;
import com.example.demo.repository.TaskRepository;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    private static final Pattern SAFE_COMMAND_PATTERN = Pattern.compile("^[a-zA-Z0-9\\s\\-_\\.]+$");

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Optional<Task> getTaskById(String id) {
        return taskRepository.findById(id);
    }

    public Task saveTask(Task task) {
        validateCommand(task.getCommand());
        return taskRepository.save(task);
    }

    public void deleteTask(String id) {
        taskRepository.deleteById(id);
    }

    public List<Task> findTasksByName(String name) {
        return taskRepository.findByNameContainingIgnoreCase(name);
    }

    public TaskExecution executeTask(String id) throws Exception {
        Task task = taskRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));

        validateCommand(task.getCommand());

        Date startTime = new Date();
        String output = runShellCommand(task.getCommand());
        Date endTime = new Date();

        TaskExecution execution = new TaskExecution(startTime, endTime, output);
        task.getTaskExecutions().add(execution);
        taskRepository.save(task);

        return execution;
    }

    private void validateCommand(String command) {
        if (!SAFE_COMMAND_PATTERN.matcher(command).matches()) {
            throw new IllegalArgumentException("Unsafe or unsupported characters in command");
        }
    }

    private String runShellCommand(String command) throws Exception {
    ProcessBuilder builder = new ProcessBuilder();
    if (System.getProperty("os.name").toLowerCase().contains("win")) {
        builder.command("cmd.exe", "/c", command);
    } else {
        builder.command("sh", "-c", command);
    }

    Process process = builder.start();
    BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
    BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));

    StringBuilder output = new StringBuilder();
    StringBuilder errorOutput = new StringBuilder();

    String line;
    while ((line = reader.readLine()) != null) {
        output.append(line).append("\n");
    }
    String errLine;
    while ((errLine = errorReader.readLine()) != null) {
        errorOutput.append(errLine).append("\n");
    }

    int exitCode = process.waitFor();
    if (exitCode != 0) {
        throw new RuntimeException("Command execution failed with exit code " + exitCode + ": " + errorOutput.toString());
    }

    return output.toString().trim();
}

}
