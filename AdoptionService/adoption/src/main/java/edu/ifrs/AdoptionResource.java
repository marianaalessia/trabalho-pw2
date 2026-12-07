package edu.ifrs;

import java.time.LocalDate;
import java.util.List;

import org.eclipse.microprofile.rest.client.inject.RestClient;

import edu.ifrs.api.AdoptionAPI;
import edu.ifrs.client.AdopterService;
import edu.ifrs.client.AnimalService;
import edu.ifrs.model.Adoption;
import edu.ifrs.model.Animal;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

// gerencia as adoções consultando o animal service e o adopter service

@Path("/adoptions")
public class AdoptionResource implements AdoptionAPI {

    @Inject
    @RestClient
    AnimalService animalService;

    @Inject
    @RestClient
    AdopterService adopterService;

    // REGISTRA UMA ADOÇÃO
    @Override
    @POST
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addAdoption(Adoption adoption) {
        // precisa informar o animal e o adotante
        if (adoption.animal_Id == null || adoption.adopter_Id == null) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }

        // verifica se o animal existe
        Animal animal;
        try {
            animal = animalService.getAnimal(adoption.animal_Id);
        } catch (WebApplicationException e) {
            if (e.getResponse().getStatus() == Response.Status.NOT_FOUND.getStatusCode()) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }
            throw e;
        }

        // verifica se o adotante existe
        try {
            adopterService.getAdopter(adoption.adopter_Id);
        } catch (WebApplicationException e) {
            if (e.getResponse().getStatus() == Response.Status.NOT_FOUND.getStatusCode()) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }
            throw e;
        }

       // um animal só pode ter uma adoção
        if (Adoption.count("animal_Id", adoption.animal_Id) > 0) {
            return Response.status(Response.Status.CONFLICT).build();
        }
        
        // verifica se o animal está disponível
        if (!Boolean.TRUE.equals(animal.available())) {
            return Response.status(Response.Status.CONFLICT).build();
        }

        // marca o animal como indisponível no animal service
        animalService.updateAnimal(animal.id(),
                new Animal(animal.id(), animal.name(), animal.species(), animal.age(), false));

        adoption.id = null; 
        adoption.date = LocalDate.now();
        adoption.status = "CONCLUIDA";
        adoption.persist();
        return Response.status(Response.Status.CREATED).entity(adoption).build();
    }

    // LISTA AS ADOÇÕES
    @Override
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Adoption> listAdoptions() {
        return Adoption.listAll();
    }

    // BUSCA UMA ADOÇÃO PELO ID
    @Override
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAdoption(@PathParam("id") Long id) {
        Adoption adoption = Adoption.findById(id);
        if (adoption == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(adoption).build();
    }

    // BUSCA A ADOÇÃO DE UM ANIMAL
    @Override
    @GET
    @Path("/animal/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAdoptionByAnimal(@PathParam("id") Long id) {
        Adoption adoption = Adoption.find("animal_Id", id).firstResult();
        if (adoption == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(adoption).build();
    }

    // BUSCA AS ADOÇÕES DE UM ADOTANTE
    @Override
    @GET
    @Path("/adopter/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Adoption> getAdoptionsByAdopter(@PathParam("id") Long id) {
        return Adoption.list("adopter_Id", id);
    }

    // REMOVE UMA ADOÇÃO
    @Override
    @DELETE
    @Path("/{id}")
    @Transactional
    public Response removeAdoption(@PathParam("id") Long id) {
        Adoption adoption = Adoption.findById(id);
        if (adoption == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        Long animalId = adoption.animal_Id;
        adoption.delete();

        // o animal volta a ficar disponível
        try {
            Animal animal = animalService.getAnimal(animalId);
            animalService.updateAnimal(animal.id(),
                    new Animal(animal.id(), animal.name(), animal.species(), animal.age(), true));
        } catch (WebApplicationException e) {
            // o animal não existe mais
        }
        return Response.noContent().build();
    }
}