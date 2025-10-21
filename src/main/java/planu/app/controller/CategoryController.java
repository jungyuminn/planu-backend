package planu.app.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import planu.app.api.CategoryApiSpecification;
import planu.app.dto.request.category.CreateCategoryRequest;
import planu.app.dto.request.category.UpdateCategoryRequest;
import planu.app.dto.response.category.CreateCategoryResponse;
import planu.app.dto.response.category.DeleteCategoriesResponse;
import planu.app.dto.response.category.GetCategoryResponse;
import planu.app.dto.response.category.UpdateCategoryResponse;
import planu.app.service.CategoryService;

import java.util.List;

@RestController
@RequestMapping("/category")
@RequiredArgsConstructor
public class CategoryController implements CategoryApiSpecification {

    private final CategoryService categoryService;

    @PostMapping("/")
    public ResponseEntity<CreateCategoryResponse> createTodos(@RequestAttribute("userReferenceId") String userReferenceId,
                                                              @Valid @RequestBody CreateCategoryRequest createCategoryRequest) {

        CreateCategoryResponse createCategoryResponse = categoryService.createCategory(userReferenceId, createCategoryRequest);

        return ResponseEntity.ok(createCategoryResponse);
    }

    @GetMapping("/")
    public ResponseEntity<List<GetCategoryResponse>> getCategories(@RequestAttribute("userReferenceId") String userReferenceId) {

        List<GetCategoryResponse> getCategoryResponses = categoryService.getCategory(userReferenceId);

        return ResponseEntity.ok(getCategoryResponses);
    }


    @GetMapping("/{email}")
    public ResponseEntity<List<GetCategoryResponse>> getCategoryByEmail(@RequestAttribute("userReferenceId") String userReferenceId,
                                                                        @PathVariable String email) {

        List<GetCategoryResponse> getCategoryResponses = categoryService.getCategoryByEmail(email);

        return ResponseEntity.ok(getCategoryResponses);
    }

    @PutMapping("/{categoryId}")
    public ResponseEntity<UpdateCategoryResponse> updateCategory(@RequestAttribute("userReferenceId") String userReferenceId,
                                                                 @RequestBody UpdateCategoryRequest updateCategoryRequest,
                                                                 @PathVariable Long categoryId) {

        UpdateCategoryResponse updateCategoryResponse = categoryService.updateCategory(userReferenceId, categoryId, updateCategoryRequest);

        return ResponseEntity.ok(updateCategoryResponse);
    }

    @DeleteMapping("/")
    public ResponseEntity<DeleteCategoriesResponse> deleteCategories(@RequestAttribute("userReferenceId") String userReferenceId,
                                                                     @RequestParam List<Long> categoryIds) {

        DeleteCategoriesResponse deleteCategoriesResponse = categoryService.deleteCategories(userReferenceId, categoryIds);

        return ResponseEntity.ok(deleteCategoriesResponse);
    }
}
