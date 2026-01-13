package org.proyecto.usuarios.middleware;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDateTime;

/**
 * Interceptor (Middleware) para registro de solicitudes HTTP
 *
 * PROPÓSITO:
 * - Registrar todas las solicitudes entrantes (método, URL, IP)
 * - Medir el tiempo de respuesta de cada petición
 * - Facilitar debugging y monitoreo de la aplicación
 * - Registrar el código de estado de las respuestas
 */
@Component
public class LoggingInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(LoggingInterceptor.class);

    // Se ejecuta ANTES de que el controlador procese la petición
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response,
                             Object handler) throws Exception {

        long startTime = System.currentTimeMillis();
        request.setAttribute("startTime", startTime);

        logger.info("=== INICIO PETICIÓN ===");
        logger.info("Timestamp: {}", LocalDateTime.now());
        logger.info("Método: {}", request.getMethod());
        logger.info("URI: {}", request.getRequestURI());
        logger.info("IP Cliente: {}", obtenerIPCliente(request));
        logger.info("User-Agent: {}", request.getHeader("User-Agent"));

        // Retornar true para continuar con el procesamiento
        return true;
    }

    // Se ejecuta DESPUÉS de que el controlador procese la petición
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response,
                           Object handler, ModelAndView modelAndView) throws Exception {
        logger.info("Controlador ejecutado correctamente");
    }

    // Se ejecuta DESPUÉS de completar toda la petición
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) throws Exception {

        long startTime = (Long) request.getAttribute("startTime");
        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;

        logger.info("Estado HTTP: {}", response.getStatus());
        logger.info("Tiempo de ejecución: {} ms", executionTime);
        logger.info("=== FIN PETICIÓN ===\n");

        // Si hubo una excepción, la registramos
        if (ex != null) {
            logger.error("Excepción durante la petición: {}", ex.getMessage());
        }
    }

    // Método auxiliar para obtener la IP real del cliente
    private String obtenerIPCliente(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }
}
