package edu.ifrs.client;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import edu.ifrs.model.Adopter;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;


@RegisterRestClient(baseUri = "http://localhost:8082/adopters")
@ApplicationScoped 
public interface AdopterService {
    @GET 
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    Adopter getAdopter(@PathParam("id") Long id);

}