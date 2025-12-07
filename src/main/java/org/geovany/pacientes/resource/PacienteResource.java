package org.geovany.pacientes.resource;
/*
 *Autor: Geovany Alvaro
 * Fecha:07/12/2025
 * Clase: PacienteResource
 * Version: Primera version
 */
import org.geovany.pacientes.dao.PacienteDAO;
import org.geovany.pacientes.model.Paciente;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.List;

/**
 * PacienteResource:
 *
 * Esta clase expone los servicios REST para gestionar pacientes.
 * Aquí se definen los endpoints que el frontend consume.
 *
 * Todos los endpoints empiezan con:
 *     /api/pacientes
 * porque en RestApplication definimos @ApplicationPath("/api")
 *
 * Esta clase maneja:
 *  - GET    /pacientes          → listar todos
 *  - GET    /pacientes/{id}     → obtener por id
 *  - POST   /pacientes          → crear paciente
 *  - PUT    /pacientes/{id}     → actualizar paciente
 *  - PUT    /pacientes/{id}/estado?activo=true  → activar/desactivar
 */
@Path("/pacientes")
@Produces(MediaType.APPLICATION_JSON) // las respuestas serán JSON
@Consumes(MediaType.APPLICATION_JSON) // los datos recibidos serán JSON
public class PacienteResource {

    // DAO encargado de interactuar con la base de datos
    private final PacienteDAO dao = new PacienteDAO();

    /* ======================================================
       GET  /api/pacientes
       Devuelve la lista completa de pacientes
       ====================================================== */
    @GET
    public List<Paciente> getAll() {
        return dao.findAll();
    }

    /* ======================================================
       GET  /api/pacientes/{id}
       Devuelve UN paciente según su ID
       ====================================================== */
    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") int id) {

        Paciente p = dao.findById(id);

        // Si no existe, enviar "404 Not Found"
        if (p == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        // Si existe, devolverlo como JSON
        return Response.ok(p).build();
    }

    /* ======================================================
       POST /api/pacientes
       Crea un nuevo paciente
       Recibe JSON como:
       {
         "nombre": "...",
         "correo": "...",
         "edad": 25,
         ...
       }
       ====================================================== */
    @POST
    public Response create(Paciente p) {

        // Si no se envía estado, por defecto el paciente será activo
        if (!p.isEstado()) {
            p.setEstado(true);
        }

        // Insertar en la BD
        dao.create(p);

        // Crear respuesta 201 con la URL del nuevo recurso
        return Response.created(URI.create("/api/pacientes/" + p.getId()))
                .entity(p)
                .build();
    }

    /* ======================================================
       PUT /api/pacientes/{id}
       Actualiza datos de un paciente existente
       No cambia el estado (activo/inactivo)
       ====================================================== */
    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") int id, Paciente p) {

        // Verificar si existe el paciente
        Paciente existente = dao.findById(id);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        // Realizar actualización
        dao.update(id, p);

        return Response.ok().build(); // 200 OK sin contenido adicional
    }

    /* ======================================================
       PUT /api/pacientes/{id}/estado?activo=true/false
       Cambia el estado del paciente:
       - activo = true  → activar
       - activo = false → desactivar
       ====================================================== */
    @PUT
    @Path("/{id}/estado")
    public Response cambiarEstado(@PathParam("id") int id,
                                  @QueryParam("activo") boolean activo) {

        // Verificar si el paciente existe
        Paciente existente = dao.findById(id);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        // Actualizar estado en la base de datos
        dao.updateEstado(id, activo);

        return Response.noContent().build(); // 204 No Content
    }
}
