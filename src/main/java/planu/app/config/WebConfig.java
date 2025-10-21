package planu.app.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import planu.app.interceptor.AuthInterceptor;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    private final AuthInterceptor authInterceptor;

    public WebConfig(AuthInterceptor authInterceptor) {
        this.authInterceptor = authInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/category/**")
                .addPathPatterns("/todo/**")
                .addPathPatterns("/todo_someday/**")
                .addPathPatterns("/sticker/**")
                .addPathPatterns("/shop_color/**")
                .addPathPatterns("/shop_sticker/**")
                .addPathPatterns("/purchase_color/**")
                .addPathPatterns("/purchase_sticker/**")
                .addPathPatterns("/coupon/**")
                .addPathPatterns("/coupon_usage/**");
    }
}