package org.geovany.pacientes.config;
/*
 *Autor: Geovany Alvaro
 * Fecha:07/12/2025
 * Clase: CorsFilter
 * Version: Primera version
*/
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;
import java.io.IOException;

/**
 * Filtro CORS:
 * Permite que el frontend pueda hacer peticiones al backend.
 *
 * Sin este filtro, el navegador bloquearía las solicitudes porque
 * el frontend corre en http://localhost:5173 y el backend en otro puerto.
 *
 * @Provider indica que este filtro se activa automáticamente.
 */
@Provider
public class CorsFilter implements ContainerResponseFilter {

    /**
     * Este método se ejecuta en cada respuesta enviada por la API.
     * Aquí agregamos las cabeceras necesarias para habilitar CORS.
     */
    @Override
    public void filter(ContainerRequestContext requestContext,
                       ContainerResponseContext responseContext) throws IOException {

        // Permitir solicitudes del frontend (Vue)
        responseContext.getHeaders().putSingle(
                "Access-Control-Allow-Origin",
                "http://localhost:5173"
        );

        // Permitir envío de cookies, tokens o cabeceras especiales
        responseContext.getHeaders().putSingle(
                "Access-Control-Allow-Credentials", "true"
        );

        // Qué cabeceras puede enviar el frontend
        responseContext.getHeaders().putSingle(
                "Access-Control-Allow-Headers",
                "origin, content-type, accept, authorization"
        );

        // Métodos permitidos en la API
        responseContext.getHeaders().putSingle(
                "Access-Control-Allow-Methods",
                "GET, POST, PUT, DELETE, OPTIONS, HEAD"
        );
    }
}
