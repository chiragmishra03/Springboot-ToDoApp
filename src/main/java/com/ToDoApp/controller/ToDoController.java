package com.ToDoApp.controller;

import com.ToDoApp.ToDo;
import com.ToDoApp.service.ToDoService;
import com.ToDoApp.utility.response.ApiResponse;
import com.ToDoApp.utility.response.ResponseUtility;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ToDoController {

    private static List<ToDo> toDoList;

    private ToDoService toDoService;

    public ToDoController(ToDoService toDoService){
        this.toDoService = toDoService;
        toDoList = new ArrayList<>();
        toDoList.add(new ToDo(1,false,"Todo 1",1));
        toDoList.add(new ToDo(2,false,"Todo 2",2));
    }

    @GetMapping("/todo")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<ApiResponse<List<ToDo>>> getTodo(@RequestParam(required = false,defaultValue = "false") boolean isCompleted) {
        List<ToDo> responseToDo = toDoList.stream().filter(toDo -> toDo.isCompleted()==isCompleted).toList();
        return ResponseUtility.success(HttpStatus.OK,"All todos retrieved successfully",responseToDo);
    }

    @PostMapping("/todo")
    public ResponseEntity<ApiResponse<ToDo>> createToDo(@RequestBody ToDo toDo){
        toDoList.add(toDo);
        return ResponseUtility.success(HttpStatus.OK, "Item Added Successfully",toDo);
    }

    @GetMapping("/todo/{toDoId}")
    public ResponseEntity<ApiResponse<ToDo>> getToDoById(@PathVariable Long toDoId){
        for(ToDo t:toDoList) {
            if (t.getId() == toDoId) {
                return ResponseUtility.success(HttpStatus.OK, "Item retrieved successfully", t);
            }
        }
        return ResponseUtility.success(HttpStatus.OK, "Item not found",null);
    }

}
