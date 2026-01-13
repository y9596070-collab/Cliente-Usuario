package org.proyecto.usuarios.config;

import org.proyecto.usuarios.middleware.LoggingInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private LoggingInterceptor loggingInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // Registrar el interceptor para todas las rutas
        registry.addInterceptor(loggingInterceptor)
                .addPathPatterns("/**") // Aplicar a todas las rutas
                .excludePathPatterns("/error"); // Excluir rutas de error
    }
}
