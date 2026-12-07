package edu.ifrs;

import java.util.List;

import edu.ifrs.api.AdopterAPI;
import edu.ifrs.model.Adopter;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

// gerencia os adotantes (guardados no banco de dados)

@Path("/adopters")
public class AdopterResource implements AdopterAPI {

    // CADASTRA UM NOVO ADOTANTE
    @Override
    @POST
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addAdopter(Adopter adopter) {
        adopter.id = null; // o id é gerado pelo banco
        adopter.persist();
        return Response.status(Response.Status.CREATED).entity(adopter).build();
    }

    // LISTA OS ADOTANTES
    @Override
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Adopter> listAdopters() {
        return Adopter.listAll();
    }

    // BUSCA UM ADOTANTE PELO ID
    @Override
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAdopter(@PathParam("id") Long id) {
        Adopter adopter = Adopter.findById(id);
        if (adopter == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(adopter).build();
    }

    // ATUALIZA UM ADOTANTE
    @Override
    @PUT
    @Path("/{id}")
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateAdopter(@PathParam("id") Long id, Adopter adopter) {
        Adopter saved = Adopter.findById(id);
        if (saved == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        saved.name = adopter.name;
        saved.email = adopter.email;
        saved.phone = adopter.phone;
        return Response.ok(saved).build();
    }

    // REMOVE UM ADOTANTE
    @Override
    @DELETE
    @Path("/{id}")
    @Transactional
    public Response removeAdopter(@PathParam("id") Long id) {
        boolean removed = Adopter.deleteById(id);
        if (!removed) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}