package org.geovany.pacientes.dao;
/*
 *Autor: Geovany Alvaro
 * Fecha:07/12/2025
 * Clase: PacienteDAO
 * Version: Primera version
 */
import org.geovany.pacientes.model.Paciente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * PacienteDAO:
 * Esta clase se encarga de realizar TODAS las operaciones
 * con la base de datos relacionadas al paciente.
 *
 * Contiene métodos CRUD usando JDBC:
 *  - findAll()       → listar pacientes
 *  - findById()      → buscar por ID
 *  - create()        → registrar paciente
 *  - update()        → actualizar paciente
 *  - updateEstado()  → activar/desactivar
 *
 * Es el puente entre la API y la base de datos.
 */
public class PacienteDAO {

    /* ============================================
       DATOS DE CONEXIÓN A LA BASE DE DATOS (JDBC)
       ============================================ */
    private static final String URL =
            "jdbc:mysql://localhost:3307/db_pacientes?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "root123";

    /**
     * Carga del driver de MySQL.
     * Esto permite que Java pueda conectarse a MySQL.
     */
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("No se encontró el driver de MySQL", e);
        }
    }

    /**
     * Abre una conexión nueva a la base de datos cada vez que se necesita.
     * @return Conexión activa a MySQL
     */
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    /* ================================
       MÉTODO: Listar todos los pacientes
       ================================ */
    public List<Paciente> findAll() {
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, correo, edad, direccion, cedula, estado FROM paciente";

        // try-with-resources: cierra conexión, statement y resultset automáticamente
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Leer cada fila encontrada y convertirla en objeto Paciente
            while (rs.next()) {
                lista.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error consultando pacientes", e);
        }
        return lista;
    }

    /* ================================
       MÉTODO: Buscar paciente por ID
       ================================ */
    public Paciente findById(int id) {
        String sql = "SELECT id, nombre, correo, edad, direccion, cedula, estado FROM paciente WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // reemplaza el "?" por el ID recibido
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                // Si encuentra una fila, devuelve el paciente
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error buscando paciente por id", e);
        }

        return null; // si no existe dicho paciente
    }

    /* ================================
       MÉTODO: Crear nuevo paciente
       ================================ */
    public void create(Paciente p) {
        String sql = "INSERT INTO paciente (nombre, correo, edad, direccion, cedula, estado) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            // Asignamos valores a los parámetros del INSERT
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getCorreo());
            ps.setInt(3, p.getEdad());
            ps.setString(4, p.getDireccion());
            ps.setString(5, p.getCedula());
            ps.setBoolean(6, p.isEstado());

            ps.executeUpdate();

            // Obtener el ID generado automáticamente (AUTO_INCREMENT)
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    p.setId(keys.getInt(1));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error insertando paciente", e);
        }
    }

    /* ================================
       MÉTODO: Actualizar datos de un paciente
       ================================ */
    public void update(int id, Paciente p) {
        String sql = "UPDATE paciente SET nombre = ?, correo = ?, edad = ?, direccion = ?, cedula = ? " +
                "WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getCorreo());
            ps.setInt(3, p.getEdad());
            ps.setString(4, p.getDireccion());
            ps.setString(5, p.getCedula());
            ps.setInt(6, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error actualizando paciente", e);
        }
    }

    /* ================================
       MÉTODO: Activar / Desactivar paciente
       ================================ */
    public void updateEstado(int id, boolean activo) {
        String sql = "UPDATE paciente SET estado = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBoolean(1, activo);
            ps.setInt(2, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error cambiando estado de paciente", e);
        }
    }

    /* ================================
       MÉTODO PRIVADO: Convertir una fila SQL
                        en objeto Paciente
       ================================ */
    private Paciente mapRow(ResultSet rs) throws SQLException {
        Paciente p = new Paciente();

        p.setId(rs.getInt("id"));
        p.setNombre(rs.getString("nombre"));
        p.setCorreo(rs.getString("correo"));
        p.setEdad(rs.getInt("edad"));
        p.setDireccion(rs.getString("direccion"));
        p.setCedula(rs.getString("cedula"));
        p.setEstado(rs.getBoolean("estado"));

        return p;
    }
}
