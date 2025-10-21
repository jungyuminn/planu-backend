package planu.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import planu.app.dto.request.category.CreateCategoryRequest;
import planu.app.dto.request.category.UpdateCategoryRequest;
import planu.app.dto.response.category.CreateCategoryResponse;
import planu.app.dto.response.category.DeleteCategoriesResponse;
import planu.app.dto.response.category.GetCategoryResponse;
import planu.app.dto.response.category.UpdateCategoryResponse;
import planu.app.entity.*;
import planu.app.exception.CustomException;
import planu.app.exception.ErrorCode;
import planu.app.repository.*;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    private final TodoRepository todoRepository;
    private final TodoSomedayRepository todoSomedayRepository;

    public Category getCategoryById(Long categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new CustomException(ErrorCode.CATEGORY_NOT_FOUND));
    }

    private void createDefaultCategory(String userReferenceId, String name, String color) {
        Category category = Category.of(
                userReferenceId,
                name,
                color,
                false
        );

        categoryRepository.save(category);
    }

    @Transactional
    public void createDefaultCategory(String userReferenceId) {
        createDefaultCategory(userReferenceId, "일상", "ff9d9dff");
        createDefaultCategory(userReferenceId, "업무", "ffffc09d");
        createDefaultCategory(userReferenceId, "여행", "ff9dd9ff");
    }

    @Transactional
    public CreateCategoryResponse createCategory(String userReferenceId, CreateCategoryRequest createCategoryRequest) {
        Category category = Category.of(
                userReferenceId,
                createCategoryRequest.name(),
                createCategoryRequest.color(),
                createCategoryRequest.isPrivate()
        );

        categoryRepository.save(category);

        return CreateCategoryResponse.of(category.getId());
    }

    @Transactional(readOnly = true)
    public List<GetCategoryResponse> getCategory(String userReferenceId) {
        List<Category> categories = categoryRepository.findByUserReferenceId(userReferenceId);

        return categories.stream()
                .map(category -> GetCategoryResponse.of(
                        category.getId(),
                        category.getName(),
                        category.getColor(),
                        category.isPrivate()
                ))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<GetCategoryResponse> getCategoryByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new CustomException(ErrorCode.USER_NOT_FOUND));

        List<Category> categories = categoryRepository.findByUserReferenceId(user.getUserReferenceId());

        return categories.stream()
                .map(category -> GetCategoryResponse.of(
                        category.getId(),
                        category.getName(),
                        category.getColor(),
                        category.isPrivate()
                ))
                .collect(Collectors.toList());
    }

    @Transactional
    public UpdateCategoryResponse updateCategory(String userReferenceId, Long categoryId, UpdateCategoryRequest updateCategoryRequest) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new CustomException(ErrorCode.CATEGORY_NOT_FOUND));

        if (!category.getUserReferenceId().equals(userReferenceId)) {
            throw new CustomException(ErrorCode.CATEGORY_NOT_FOUND_FOR_USER);
        }

        category.setName(updateCategoryRequest.name());
        category.setColor(updateCategoryRequest.color());
        category.setPrivate(updateCategoryRequest.isPrivate());

        categoryRepository.save(category);

        return UpdateCategoryResponse.of(
                category.getId(),
                category.getName(),
                category.getColor(),
                category.isPrivate()
        );
    }

    @Transactional
    public void deleteCategory(String userReferenceId, Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new CustomException(ErrorCode.CATEGORY_NOT_FOUND));

        if (!category.getUserReferenceId().equals(userReferenceId)) {
            throw new CustomException(ErrorCode.CATEGORY_NOT_FOUND_FOR_USER);
        }

        todoRepository.deleteByCategoryId(categoryId);
        todoSomedayRepository.deleteByCategoryId(categoryId);
        categoryRepository.deleteById(categoryId);
    }

    @Transactional
    public DeleteCategoriesResponse deleteCategories(String userReferenceId, List<Long> categoryIds) {
        for (Long categoryId : categoryIds) {
            deleteCategory(userReferenceId, categoryId);
        }

        return DeleteCategoriesResponse.of(categoryIds);
    }
}
