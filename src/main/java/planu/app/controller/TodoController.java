package planu.app.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import planu.app.api.TodoApiSpecification;
import planu.app.dto.request.todo.CreateTodosRequest;
import planu.app.dto.request.todo.CreateTodoRequest;
import planu.app.dto.request.todo.UpdateTodoRequest;
import planu.app.dto.response.todo.*;
import planu.app.service.TodoService;

import java.util.List;

@RestController
@RequestMapping("/todo")
@RequiredArgsConstructor
public class TodoController implements TodoApiSpecification {

    private final TodoService todoService;

    @PostMapping("/")
    public ResponseEntity<CreateTodoResponse> createTodo(@RequestAttribute("userReferenceId") String userReferenceId,
                                                         @Valid @RequestBody CreateTodoRequest createTodoRequest) {

        CreateTodoResponse createTodoResponse = todoService.createTodo(userReferenceId, createTodoRequest);

        return ResponseEntity.ok(createTodoResponse);
    }

    @PostMapping("/todos")
    public ResponseEntity<CreateTodosResponse> createTodos(@RequestAttribute("userReferenceId") String userReferenceId,
                                                           @Valid @RequestBody CreateTodosRequest createTodosRequest) {

        CreateTodosResponse createTodosResponse = todoService.createTodos(userReferenceId, createTodosRequest);

        return ResponseEntity.ok(createTodosResponse);
    }

    @GetMapping("/")
    public ResponseEntity<List<GetTodoResponse>> getTodo(@RequestAttribute("userReferenceId") String userReferenceId) {

        List<GetTodoResponse> getTodoResponses = todoService.getTodo(userReferenceId);

        return ResponseEntity.ok(getTodoResponses);
    }

    @GetMapping("/{email}")
    public ResponseEntity<List<GetTodoResponse>> getTodoByEmail(@RequestAttribute("userReferenceId") String userReferenceId,
                                                                @PathVariable String email) {

        List<GetTodoResponse> getTodoResponses = todoService.getTodoByEmail(email);

        return ResponseEntity.ok(getTodoResponses);
    }

    @PutMapping("/{todoId}")
    public ResponseEntity<UpdateTodoResponse> updateTodo(@RequestAttribute("userReferenceId") String userReferenceId,
                                                         @Valid @RequestBody UpdateTodoRequest updateTodoRequest,
                                                         @PathVariable Long todoId) {

        UpdateTodoResponse updateTodoResponse = todoService.updateTodo(userReferenceId, todoId, updateTodoRequest);

        return ResponseEntity.ok(updateTodoResponse);
    }

    @DeleteMapping("/{todoId}")
    public ResponseEntity<DeleteTodoResponse> deleteTodo(@RequestAttribute("userReferenceId") String userReferenceId,
                                                         @PathVariable Long todoId) {

        DeleteTodoResponse deleteTodoResponse = todoService.deleteTodo(userReferenceId, todoId);

        return ResponseEntity.ok(deleteTodoResponse);
    }

    @DeleteMapping("/todos")
    public ResponseEntity<DeleteTodosResponse> deleteTodos(@RequestAttribute("userReferenceId") String userReferenceId,
                                                           @RequestParam List<Long> todoIds) {

        DeleteTodosResponse deleteTodosResponse = todoService.deleteTodos(userReferenceId, todoIds);

        return ResponseEntity.ok(deleteTodosResponse);
    }
}
