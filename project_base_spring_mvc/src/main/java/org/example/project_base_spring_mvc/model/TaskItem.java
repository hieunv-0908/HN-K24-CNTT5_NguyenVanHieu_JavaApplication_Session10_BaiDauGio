package org.example.project_base_spring_mvc.model;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class TaskItem {
    private String id;
    private String title;
    @DateTimeFormat(pattern = "yyyy-MM-dd",iso = DateTimeFormat.ISO.DATE)
    private LocalDate dateLine;
    private String priority;

    public TaskItem() {
    }

    public TaskItem(String id, String title, LocalDate dateLine, String priority) {
        this.id = id;
        this.title = title;
        this.dateLine = dateLine;
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDateLine() {
        return dateLine;
    }

    public void setDateLine(LocalDate dateLine) {
        this.dateLine = dateLine;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}
