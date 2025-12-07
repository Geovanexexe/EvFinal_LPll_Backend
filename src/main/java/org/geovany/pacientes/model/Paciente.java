package org.geovany.pacientes.model;
/*
 *Autor: Geovany Alvaro
 * Fecha:07/12/2025
 * Clase: Paciente
 * Version: Primera version
 */

/**

 *
 * Representa un registro de la tabla "paciente" en la base de datos.
 *
 * Este modelo se utiliza para:
 *  - Transferir datos entre el backend y la base de datos
 *  - Enviar información como JSON al frontend
 *  - Recibir datos cuando se crea o actualiza un paciente
 *
 * Tiene los mismos campos que la tabla MySQL.
 */
public class Paciente {

    // Identificador único del paciente (clave primaria en la BD)
    private int id;

    // Nombre completo del paciente
    private String nombre;

    // Correo electrónico del paciente
    private String correo;

    // Edad en número entero
    private int edad;

    // Dirección de domicilio
    private String direccion;

    // Número de cédula ecuatoriana
    private String cedula;

    // Estado del paciente: true = activo, false = inactivo
    private boolean estado;

    /**
     * Constructor vacío.
     * Es necesario para que frameworks como JAX-RS, JSON-B o JDBC
     * puedan crear objetos automáticamente.
     */
    public Paciente() {
    }

    /* ========== GETTERS Y SETTERS ========== */

    // ID
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    // Nombre
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    // Correo
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    // Edad
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    // Dirección
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    // Cédula
    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    // Estado (activo/inactivo)
    public boolean isEstado() { return estado; }
    public void setEstado(boolean estado) { this.estado = estado; }
}
