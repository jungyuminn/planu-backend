package planu.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import planu.app.dto.request.todo.CreateTodoRequest;
import planu.app.dto.request.todo.CreateTodosRequest;
import planu.app.dto.request.todo.UpdateTodoRequest;
import planu.app.dto.response.todo.*;
import planu.app.entity.*;
import planu.app.exception.CustomException;
import planu.app.exception.ErrorCode;
import planu.app.repository.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository todoRepository;
    private final UserRepository userRepository;
    private final CategoryService categoryService;

    @Transactional
    public CreateTodoResponse createTodo(String userReferenceId, CreateTodoRequest createTodoRequest) {
        Category category = categoryService.getCategoryById(createTodoRequest.categoryId());

        Todo todo = Todo.of(
                userReferenceId,
                category,
                createTodoRequest.title(),
                createTodoRequest.memo(),
                createTodoRequest.dates(),
                createTodoRequest.startTime(),
                createTodoRequest.endTime(),
                createTodoRequest.fixed()
        );

        todoRepository.save(todo);

        return CreateTodoResponse.of(todo.getId());
    }

    @Transactional
    public CreateTodosResponse createTodos(String userReferenceId, CreateTodosRequest createTodosRequest) {
        Category category = categoryService.getCategoryById(createTodosRequest.categoryId());
        List<Long> todoIds = new ArrayList<>();

        for (LocalDate date : createTodosRequest.dates()) {
            Todo todo = Todo.of(
                    userReferenceId,
                    category,
                    createTodosRequest.title(),
                    createTodosRequest.memo(),
                    Collections.singletonList(date),
                    createTodosRequest.startTime(),
                    createTodosRequest.endTime(),
                    createTodosRequest.fixed()
            );
            todoRepository.save(todo);
            todoIds.add(todo.getId());
        }

        return CreateTodosResponse.of(todoIds);
    }

    @Transactional(readOnly = true)
    public List<GetTodoResponse> getTodo(String userReferenceId) {
        List<Todo> todos = todoRepository.findByUserReferenceId(userReferenceId);

        return todos.stream()
                .map(todo -> GetTodoResponse.of(
                        todo.getId(),
                        todo.getUserReferenceId(),
                        todo.getCategory().getId(),
                        todo.getCategory().getName(),
                        todo.getCategory().getColor(),
                        todo.getTitle(),
                        todo.getDates(),
                        todo.getStartTime(),
                        todo.getEndTime(),
                        todo.isCompleted(),
                        todo.isFixed()
                ))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<GetTodoResponse> getTodoByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new CustomException(ErrorCode.USER_NOT_FOUND));

        List<Todo> todos = todoRepository.findByUserReferenceId(user.getUserReferenceId());

        return todos.stream()
                .map(todo -> GetTodoResponse.of(
                        todo.getId(),
                        todo.getUserReferenceId(),
                        todo.getCategory().getId(),
                        todo.getCategory().getName(),
                        todo.getCategory().getColor(),
                        todo.getTitle(),
                        todo.getDates(),
                        todo.getStartTime(),
                        todo.getEndTime(),
                        todo.isCompleted(),
                        todo.isFixed()
                ))
                .collect(Collectors.toList());
    }

    @Transactional
    public UpdateTodoResponse updateTodo(String userReferenceId, Long todoId, UpdateTodoRequest updateTodoRequest) {
        Todo todo = todoRepository.findById(todoId)
                .orElseThrow(() -> new CustomException(ErrorCode.TODO_NOT_FOUND));

        if (!todo.getUserReferenceId().equals(userReferenceId)) {
            throw new CustomException(ErrorCode.TODO_NOT_FOUND_FOR_USER);
        }

        Category category = categoryService.getCategoryById(updateTodoRequest.categoryId());

        todo.setCategory(category);
        todo.setTitle(updateTodoRequest.title());
        todo.setDates(updateTodoRequest.dates());
        todo.setCompleted(updateTodoRequest.completed());
        todo.setStartTime(updateTodoRequest.startTime());
        todo.setEndTime(updateTodoRequest.endTime());

        todoRepository.save(todo);

        return UpdateTodoResponse.of(
                todo.getId(),
                userReferenceId,
                category.getId(),
                category.getName(),
                category.getColor(),
                todo.getTitle(),
                todo.getDates(),
                todo.getStartTime(),
                todo.getEndTime(),
                todo.isCompleted(),
                todo.isFixed()
        );
    }

    @Transactional
    public DeleteTodoResponse deleteTodo(String userReferenceId, Long todoId) {
        Todo todo = todoRepository.findById(todoId)
                .orElseThrow(() -> new CustomException(ErrorCode.TODO_NOT_FOUND));

        if (!todo.getUserReferenceId().equals(userReferenceId)) {
            throw new CustomException(ErrorCode.TODO_NOT_FOUND_FOR_USER);
        }

        todoRepository.deleteById(todoId);

        return DeleteTodoResponse.of(todoId);
    }

    @Transactional
    public DeleteTodosResponse deleteTodos(String userReferenceId, List<Long> todoIds) {
        List<Long> notFoundTodoIds = new ArrayList<>();

        for (Long todoId : todoIds) {
            if (!todoRepository.existsByIdAndUserReferenceId(todoId, userReferenceId)) {
                notFoundTodoIds.add(todoId);
            }
        }

        if (!notFoundTodoIds.isEmpty()) {
            throw new CustomException(ErrorCode.TODO_NOT_FOUND);
        }

        todoRepository.deleteAllById(todoIds);

        return DeleteTodosResponse.of(todoIds);
    }
}