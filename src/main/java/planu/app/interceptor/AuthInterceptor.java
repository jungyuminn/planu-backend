package planu.app.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import planu.app.exception.CustomException;
import planu.app.exception.ErrorCode;
import planu.app.util.JwtUtil;

@Component
@RequiredArgsConstructor
public class AuthInterceptor implements HandlerInterceptor {

    private final JwtUtil jwtUtil;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("Authorization");

        if (token == null || !jwtUtil.validateUserToken(token)) {
            throw new CustomException(ErrorCode.AUTHENTICATION_REQUIRED);
        }

        String userReferenceId = jwtUtil.getUserReferenceIdFromToken(token);
        request.setAttribute("userReferenceId", userReferenceId);

        return true;
    }
}
