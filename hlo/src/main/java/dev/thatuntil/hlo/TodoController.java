package dev.thatuntil.hlo;
import dev.thatuntil.hlo.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/todo")
public class TodoController {
    @Autowired
    private TodoService todoService;
    @GetMapping("/get")
    String Todo(){

        return "TODO";
    }
    @GetMapping("/{id}")
    ResponseEntity<Todo> getTodoById(@PathVariable long id){
        try {
            Todo createdtodo = todoService.getTodoById(id);
            return new ResponseEntity<>(createdtodo,HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/all")
    ResponseEntity<List<Todo>> getTodos(){
        return new ResponseEntity<List<Todo>>(todoService.getTodos(), HttpStatus.OK);
    }
    @GetMapping
    String TodoIdParam(@RequestParam("todoid") long id){
        return "Todo with id :" +id;
    }
    @PostMapping("/create")
    ResponseEntity<Todo> CreateUser(@RequestBody Todo todo){

            Todo createdtodo = todoService.createTodo(todo);
            return new ResponseEntity<>(createdtodo,HttpStatus.CREATED);

    }
    @PutMapping
    ResponseEntity<Todo>  updateTodoById(@RequestBody Todo todo){
       return new ResponseEntity<>(todoService.updateTodo(todo),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
           void deleteTodoById(@PathVariable long id){
            todoService.deleteTodoById(id);
    }
}
