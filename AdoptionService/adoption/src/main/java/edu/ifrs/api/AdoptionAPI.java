package edu.ifrs.api;

import java.util.List;

import edu.ifrs.model.Adoption;
import jakarta.ws.rs.core.Response;

// interface da API REST adoption service
public interface AdoptionAPI {

    // POST /adoptions cadastrar adoção
    Response addAdoption(Adoption adoption);

    // GET /adoptions listar adoções
    List<Adoption> listAdoptions();

    // GET /adoptions/{id}  consultar adoção
    Response getAdoption(Long id);

    // GET /adoptions/animal/{id}  consultar adoção de um animal
    Response getAdoptionByAnimal(Long id);

    // GET /adoptions/adopter/{id}  consultar adoções de um adotante
    List<Adoption> getAdoptionsByAdopter(Long id);

    // DELETE /adoptions/{id}  remover adoção
    Response removeAdoption(Long id);
}