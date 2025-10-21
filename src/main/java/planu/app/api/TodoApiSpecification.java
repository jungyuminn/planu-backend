package planu.app.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import planu.app.dto.request.todo.CreateTodoRequest;
import planu.app.dto.request.todo.CreateTodosRequest;
import planu.app.dto.request.todo.UpdateTodoRequest;
import planu.app.dto.response.todo.*;

import java.util.List;

@Tag(name = "Todo API", description = "할 일 관리 API")
@RestController
@RequestMapping("/todo")
public interface TodoApiSpecification {

    @Operation(summary = "Todo 생성", 
            description = "새로운 할 일을 생성합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @PostMapping("/")
    ResponseEntity<CreateTodoResponse> createTodo(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId,
            @Parameter(description = "Todo 생성 정보") @Valid @RequestBody CreateTodoRequest createTodoRequest);

    @Operation(summary = "여러 Todo 한번에 생성", 
            description = "여러 개의 할 일을 한번에 생성합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @PostMapping("/todos")
    ResponseEntity<CreateTodosResponse> createTodos(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId,
            @Parameter(description = "여러 Todo 생성 정보") @Valid @RequestBody CreateTodosRequest createTodosRequest);

    @Operation(summary = "내 Todo 목록 조회", 
            description = "로그인한 사용자의 모든 할 일을 조회합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @GetMapping("/")
    ResponseEntity<List<GetTodoResponse>> getTodo(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId);

    @Operation(summary = "특정 사용자 Todo 조회", 
            description = "이메일로 특정 사용자의 할 일 목록을 조회합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @GetMapping("/{email}")
    ResponseEntity<List<GetTodoResponse>> getTodoByEmail(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId,
            @Parameter(description = "조회할 사용자 이메일") @PathVariable String email);

    @Operation(summary = "Todo 수정", 
            description = "기존 할 일을 수정합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @PutMapping("/{todoId}")
    ResponseEntity<UpdateTodoResponse> updateTodo(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId,
            @Parameter(description = "Todo 수정 정보") @Valid @RequestBody UpdateTodoRequest updateTodoRequest,
            @Parameter(description = "수정할 Todo ID") @PathVariable Long todoId);

    @Operation(summary = "Todo 삭제", 
            description = "할 일을 삭제합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @DeleteMapping("/{todoId}")
    ResponseEntity<DeleteTodoResponse> deleteTodo(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId,
            @Parameter(description = "삭제할 Todo ID") @PathVariable Long todoId);

    @Operation(summary = "여러 Todo 삭제", 
            description = "여러 개의 할 일을 한번에 삭제합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @DeleteMapping("/todos")
    ResponseEntity<DeleteTodosResponse> deleteTodos(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId,
            @Parameter(description = "삭제할 Todo ID 목록") @RequestParam List<Long> todoIds);
}


