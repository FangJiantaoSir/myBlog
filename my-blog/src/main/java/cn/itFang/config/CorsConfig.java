package cn.itFang.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {
        @Override
        public void addCorsMappings(CorsRegistry registry) {
            registry.addMapping("/**")
                    .allowedOrigins("http://localhost:5173")
                    .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                    .allowedHeaders("*")
                    .allowCredentials(true)
                    .maxAge(3600);
        }

        @Override
        public void addResourceHandlers(ResourceHandlerRegistry registry) {
            // 配置 tianai-captcha 前端资源访问路径
            // tianai-captcha 的前端资源通常位于 META-INF/resources/tac/ 目录下
            registry.addResourceHandler("/tac/**")
                    .addResourceLocations("classpath:/META-INF/resources/tac/")
                    .addResourceLocations("classpath:/META-INF/resources/webjars/tianai-captcha/")
                    .addResourceLocations("classpath:/static/tac/")
                    .setCachePeriod(3600);
        }
    }
