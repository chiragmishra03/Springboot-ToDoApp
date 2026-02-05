package com.ToDoApp.service;

import com.ToDoApp.Annotation.TimeMonitor;
import org.springframework.stereotype.Service;

@Service
public class ToDoService {

    @TimeMonitor
    public void doSomething() {
        System.out.println("To do Service");
    }

}
