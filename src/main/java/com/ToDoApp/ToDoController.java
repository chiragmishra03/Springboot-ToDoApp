package com.ToDoApp;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ToDoController {

    private static List<ToDo> toDoList;

    public ToDoController(){
        toDoList = new ArrayList<>();
        toDoList.add(new ToDo(1,false,"Todo 1",1));
        toDoList.add(new ToDo(2,false,"Todo 2",2));
    }

    @GetMapping("/todo")
    @ResponseStatus(HttpStatus.OK)
    public List<ToDo> getTodo(){
        return toDoList;
    }

    @PostMapping("/todo")
    public ResponseEntity<ToDo> createToDo(@RequestBody ToDo toDo){
        toDoList.add(toDo);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDo);
    }

    @GetMapping("/todo/{toDoId}")
    public ResponseEntity<ToDo> getToDoById(@PathVariable Long toDoId){
        for(ToDo t:toDoList){
            if(t.getId()==toDoId){
                return ResponseEntity.status(HttpStatus.OK).body(t);
            }
        }
        return ResponseEntity.notFound().build();
    }
}
