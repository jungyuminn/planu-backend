package planu.app.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import planu.app.dto.request.todo_someday.CreateTodoSomedayRequest;
import planu.app.dto.request.todo_someday.UpdateTodoSomedayRequest;
import planu.app.dto.response.todo_someday.CreateTodoSomedayResponse;
import planu.app.dto.response.todo_someday.DeleteTodoSomedayResponse;
import planu.app.dto.response.todo_someday.GetTodoSomedayResponse;
import planu.app.dto.response.todo_someday.UpdateTodoSomedayResponse;

import java.util.List;

@Tag(name = "TodoSomeday API", description = "언젠가 할 일 관리 API")
@RestController
@RequestMapping("/todo_someday")
public interface TodoSomedayApiSpecification {

    @Operation(summary = "Someday 생성", 
            description = "언젠가 할 일을 생성합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @PostMapping("/")
    ResponseEntity<CreateTodoSomedayResponse> createTodoSomeday(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId,
            @Parameter(description = "Someday 생성 정보") @Valid @RequestBody CreateTodoSomedayRequest createTodoSomedayRequest);

    @Operation(summary = "Someday 목록 조회", 
            description = "로그인한 사용자의 언젠가 할 일 목록을 조회합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @GetMapping("/")
    ResponseEntity<List<GetTodoSomedayResponse>> getTodoSomeday(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId);

    @Operation(summary = "Someday 수정", 
            description = "언젠가 할 일을 수정합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @PutMapping("/{todoSomedayId}")
    ResponseEntity<UpdateTodoSomedayResponse> updateTodoSomeday(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId,
            @Parameter(description = "Someday 수정 정보") @Valid @RequestBody UpdateTodoSomedayRequest updateTodoSomedayRequest,
            @Parameter(description = "수정할 Someday ID") @PathVariable Long todoSomedayId);

    @Operation(summary = "Someday 삭제", 
            description = "언젠가 할 일을 삭제합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @DeleteMapping("/{todoSomedayId}")
    ResponseEntity<DeleteTodoSomedayResponse> deleteTodoSomeday(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId,
            @Parameter(description = "삭제할 Someday ID") @PathVariable Long todoSomedayId);
}


