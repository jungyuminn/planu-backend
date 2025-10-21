package planu.app.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import planu.app.dto.request.category.CreateCategoryRequest;
import planu.app.dto.request.category.UpdateCategoryRequest;
import planu.app.dto.response.category.CreateCategoryResponse;
import planu.app.dto.response.category.DeleteCategoriesResponse;
import planu.app.dto.response.category.GetCategoryResponse;
import planu.app.dto.response.category.UpdateCategoryResponse;

import java.util.List;

@Tag(name = "카테고리 API", description = "할 일 카테고리 관리 API")
@RestController
@RequestMapping("/category")
public interface CategoryApiSpecification {

    @Operation(summary = "카테고리 생성", 
            description = "새로운 카테고리를 생성합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @PostMapping("/")
    ResponseEntity<CreateCategoryResponse> createTodos(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId,
            @Parameter(description = "카테고리 생성 정보") @Valid @RequestBody CreateCategoryRequest createCategoryRequest);

    @Operation(summary = "내 카테고리 목록 조회", 
            description = "로그인한 사용자의 모든 카테고리를 조회합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @GetMapping("/")
    ResponseEntity<List<GetCategoryResponse>> getCategories(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId);

    @Operation(summary = "특정 사용자 카테고리 조회", 
            description = "이메일로 특정 사용자의 카테고리 목록을 조회합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @GetMapping("/{email}")
    ResponseEntity<List<GetCategoryResponse>> getCategoryByEmail(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId,
            @Parameter(description = "조회할 사용자 이메일") @PathVariable String email);

    @Operation(summary = "카테고리 수정", 
            description = "기존 카테고리 정보를 수정합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @PutMapping("/{categoryId}")
    ResponseEntity<UpdateCategoryResponse> updateCategory(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId,
            @Parameter(description = "카테고리 수정 정보") @RequestBody UpdateCategoryRequest updateCategoryRequest,
            @Parameter(description = "수정할 카테고리 ID") @PathVariable Long categoryId);

    @Operation(summary = "카테고리 삭제", 
            description = "하나 이상의 카테고리를 삭제합니다.",
            security = @SecurityRequirement(name = "Authorization"))
    @DeleteMapping("/")
    ResponseEntity<DeleteCategoriesResponse> deleteCategories(
            @Parameter(hidden = true) @RequestAttribute("userReferenceId") String userReferenceId,
            @Parameter(description = "삭제할 카테고리 ID 목록") @RequestParam List<Long> categoryIds);
}


