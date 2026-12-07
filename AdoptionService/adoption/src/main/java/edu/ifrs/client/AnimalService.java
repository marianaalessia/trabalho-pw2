package edu.ifrs.client;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import edu.ifrs.model.Animal;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

// vai consumir o animal service
@RegisterRestClient(baseUri = "http://localhost:8081/animals")
@ApplicationScoped 
public interface AnimalService {

    @GET 
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    Animal getAnimal(@PathParam("id") Long id); 

    @PUT 
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    Animal updateAnimal(@PathParam("id") Long id, Animal animal);

}
