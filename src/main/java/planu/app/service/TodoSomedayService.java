package planu.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import planu.app.dto.request.todo_someday.CreateTodoSomedayRequest;
import planu.app.dto.request.todo_someday.UpdateTodoSomedayRequest;
import planu.app.dto.response.todo_someday.CreateTodoSomedayResponse;
import planu.app.dto.response.todo_someday.DeleteTodoSomedayResponse;
import planu.app.dto.response.todo_someday.GetTodoSomedayResponse;
import planu.app.dto.response.todo_someday.UpdateTodoSomedayResponse;
import planu.app.entity.Category;
import planu.app.entity.TodoSomeday;
import planu.app.exception.CustomException;
import planu.app.exception.ErrorCode;
import planu.app.repository.TodoSomedayRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TodoSomedayService {

    private final TodoSomedayRepository todoSomedayRepository;
    private final CategoryService categoryService;

    @Transactional
    public CreateTodoSomedayResponse createTodoSomeday(String userReferenceId, CreateTodoSomedayRequest createTodoSomedayRequest) {
        Category category = categoryService.getCategoryById(createTodoSomedayRequest.categoryId());
        TodoSomeday todoSomeday = TodoSomeday.of(
                userReferenceId,
                category,
                createTodoSomedayRequest.title(),
                createTodoSomedayRequest.memo(),
                createTodoSomedayRequest.fixed()
        );

        todoSomedayRepository.save(todoSomeday);

        return CreateTodoSomedayResponse.of(todoSomeday.getId());
    }

    @Transactional(readOnly = true)
    public List<GetTodoSomedayResponse> getTodoSomeday(String userReferenceId) {
        List<TodoSomeday> todoSomedays = todoSomedayRepository.findByUserReferenceId(userReferenceId);

        return todoSomedays.stream()
                .map(todoSomeday -> GetTodoSomedayResponse.of(
                        todoSomeday.getId(),
                        todoSomeday.getUserReferenceId(),
                        todoSomeday.getCategory().getId(),
                        todoSomeday.getCategory().getName(),
                        todoSomeday.getCategory().getColor(),
                        todoSomeday.getTitle(),
                        todoSomeday.getMemo(),
                        todoSomeday.isCompleted(),
                        todoSomeday.isFixed()
                ))
                .collect(Collectors.toList());
    }

    @Transactional
    public UpdateTodoSomedayResponse updateTodoSomeday(String userReferenceId, Long somedayId, UpdateTodoSomedayRequest updateTodoSomedayRequest) {
        TodoSomeday todoSomeday = todoSomedayRepository.findById(somedayId)
                .orElseThrow(() -> new CustomException(ErrorCode.TODO_SOMEDAY_NOT_FOUND));

        if (!todoSomeday.getUserReferenceId().equals(userReferenceId)) {
            throw new CustomException(ErrorCode.TODO_SOMEDAY_NOT_FOUND_FOR_USER);
        }

        Category category = categoryService.getCategoryById(updateTodoSomedayRequest.categoryId());

        todoSomeday.setCategory(category);
        todoSomeday.setTitle(updateTodoSomedayRequest.title());
        todoSomeday.setMemo(updateTodoSomedayRequest.memo());
        todoSomeday.setCompleted(updateTodoSomedayRequest.completed());
        todoSomeday.setFixed(updateTodoSomedayRequest.fixed());

        todoSomedayRepository.save(todoSomeday);

        return UpdateTodoSomedayResponse.of(
                todoSomeday.getId(),
                todoSomeday.getUserReferenceId(),
                todoSomeday.getCategory().getId(),
                todoSomeday.getCategory().getName(),
                todoSomeday.getCategory().getColor(),
                todoSomeday.getTitle(),
                todoSomeday.getMemo(),
                todoSomeday.isCompleted(),
                todoSomeday.isFixed()
        );
    }

    @Transactional
    public DeleteTodoSomedayResponse deleteTodoSomeday(String userReferenceId, Long todoSomedayId) {
        TodoSomeday todoSomeday = todoSomedayRepository.findById(todoSomedayId)
                .orElseThrow(() -> new CustomException(ErrorCode.TODO_SOMEDAY_NOT_FOUND));

        if (!todoSomeday.getUserReferenceId().equals(userReferenceId)) {
            throw new CustomException(ErrorCode.TODO_SOMEDAY_NOT_FOUND_FOR_USER);
        }

        todoSomedayRepository.deleteById(todoSomedayId);

        return DeleteTodoSomedayResponse.of(todoSomedayId);
    }
}
