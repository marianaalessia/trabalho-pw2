package edu.ifrs;

import java.util.List;

import edu.ifrs.api.AnimalAPI;
import edu.ifrs.model.Animal;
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

// gerencia os animais que estão para adoção (banco de dados)

@Path("/animals")
public class AnimalResource implements AnimalAPI {

    // ADICIONA UM NOVO ANIMAL
    @Override
    @POST
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addAnimal(Animal animal) {
        animal.id = null; // o id é gerado pelo banco
        animal.available = true; // todo animal novo está disponível
        animal.persist();
        return Response.status(Response.Status.CREATED).entity(animal).build();
    }

    // LISTA OS ANIMAIS
    @Override
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Animal> listAnimals() {
        return Animal.listAll();
    }

    // BUSCA UM ANIMAL PELO ID
    @Override
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAnimal(@PathParam("id") Long id) {
        Animal animal = Animal.findById(id);
        // se o animal não existir, mostra a resposta
        if (animal == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(animal).build();
    }

    // ATUALIZA UM ANIMAL
    @Override
    @PUT
    @Path("/{id}")
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateAnimal(@PathParam("id") Long id, Animal animal) {
        Animal saved = Animal.findById(id);
        // se não achar pelo id
        if (saved == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        saved.name = animal.name;
        saved.species = animal.species;
        saved.age = animal.age;
        if (animal.available != null) { // só muda a disponibilidade se vier no JSON
            saved.available = animal.available;
        }
        return Response.ok(saved).build();
    }

    // REMOVE UM ANIMAL
    @Override
    @DELETE
    @Path("/{id}")
    @Transactional
    public Response removeAnimal(@PathParam("id") Long id) {
        boolean removed = Animal.deleteById(id);
        if (!removed) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}