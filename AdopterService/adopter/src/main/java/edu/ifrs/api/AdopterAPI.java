package edu.ifrs.api;

import java.util.List;

import edu.ifrs.model.Adopter;
import jakarta.ws.rs.core.Response;

// interface da API REST adopter service
public interface AdopterAPI {

    // POST /adopters cadastrar adotante
    Response addAdopter(Adopter adopter);

    // GET /adopters listar adotantes
    List<Adopter> listAdopters();

    // GET /adopters/{id} consultar adotante
    Response getAdopter(Long id);

    // PUT /adopters/{id} atualizar adotante
    Response updateAdopter(Long id, Adopter adopter);

    // DELETE /adopters/{id} remover adotante
    Response removeAdopter(Long id);
}