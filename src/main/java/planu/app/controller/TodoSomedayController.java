package planu.app.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import planu.app.api.TodoSomedayApiSpecification;
import planu.app.dto.request.todo_someday.CreateTodoSomedayRequest;
import planu.app.dto.request.todo_someday.UpdateTodoSomedayRequest;
import planu.app.dto.response.todo_someday.CreateTodoSomedayResponse;
import planu.app.dto.response.todo_someday.DeleteTodoSomedayResponse;
import planu.app.dto.response.todo_someday.GetTodoSomedayResponse;
import planu.app.dto.response.todo_someday.UpdateTodoSomedayResponse;
import planu.app.service.TodoSomedayService;

import java.util.List;

@RestController
@RequestMapping("/todo_someday")
@RequiredArgsConstructor
public class TodoSomedayController implements TodoSomedayApiSpecification {

    private final TodoSomedayService todoSomedayService;

    @PostMapping("/")
    public ResponseEntity<CreateTodoSomedayResponse> createTodoSomeday(@RequestAttribute("userReferenceId") String userReferenceId,
                                                                       @Valid @RequestBody CreateTodoSomedayRequest createTodoSomedayRequest) {

        CreateTodoSomedayResponse createTodoSomedayResponse = todoSomedayService.createTodoSomeday(userReferenceId, createTodoSomedayRequest);

        return ResponseEntity.ok(createTodoSomedayResponse);
    }

    @GetMapping("/")
    public ResponseEntity<List<GetTodoSomedayResponse>> getTodoSomeday(@RequestAttribute("userReferenceId") String userReferenceId) {

        List<GetTodoSomedayResponse> getTodoSomedayResponses = todoSomedayService.getTodoSomeday(userReferenceId);

        return ResponseEntity.ok(getTodoSomedayResponses);
    }

    @PutMapping("/{todoSomedayId}")
    public ResponseEntity<UpdateTodoSomedayResponse> updateTodoSomeday(@RequestAttribute("userReferenceId") String userReferenceId,
                                                                       @Valid @RequestBody UpdateTodoSomedayRequest updateTodoSomedayRequest,
                                                                       @PathVariable Long todoSomedayId) {

        UpdateTodoSomedayResponse updateTodoSomedayResponse = todoSomedayService.updateTodoSomeday(userReferenceId, todoSomedayId, updateTodoSomedayRequest);

        return ResponseEntity.ok(updateTodoSomedayResponse);
    }

    @DeleteMapping("/{todoSomedayId}")
    public ResponseEntity<DeleteTodoSomedayResponse> deleteTodoSomeday(@RequestAttribute("userReferenceId") String userReferenceId,
                                                                       @PathVariable Long todoSomedayId) {

        DeleteTodoSomedayResponse deleteTodoSomedayResponse = todoSomedayService.deleteTodoSomeday(userReferenceId, todoSomedayId);

        return ResponseEntity.ok(deleteTodoSomedayResponse);
    }
}
