package org.geovany.pacientes.config;
/*
 *Autor: Geovany Alvaro
 * Fecha:07/12/2025
 * Clase: RestApplication
 * Version: Primera version
 */
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 * Clase principal de configuración de JAX-RS.
 *
 * defininmos los endpoints
 * de nuestra API comenzarán con "/api".
 *
 *   http://localhost:8080/pacientes/api/pacientes
 *
 * Esta clase no necesita métodos:
 * JAX-RS detecta automáticamente los recursos, controladores y filtros.
 */
@ApplicationPath("/api")
public class RestApplication extends Application {

}
