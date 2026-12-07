package edu.ifrs.api;

import java.util.List;

import edu.ifrs.model.Animal;
import jakarta.ws.rs.core.Response;

// interface da API REST do animal service
public interface AnimalAPI {

    // POST /animals -> cadastrar animal
    Response addAnimal(Animal animal);

    // GET /animals -> listar animais
    List<Animal> listAnimals();

    // GET /animals/{id} -> consultar animal
    Response getAnimal(Long id);

    // PUT /animals/{id} -> atualizar animal
    Response updateAnimal(Long id, Animal animal);

    // DELETE /animals/{id} -> remover animal
    Response removeAnimal(Long id);
}