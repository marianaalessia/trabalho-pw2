package edu.ifrs.model;

import java.time.LocalDate;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;

/* ADOÇÃO

    id -> id da adoção (PanacheEntity)
    animal_Id -> id do animal adotado
    adopter_Id -> id do adotante
    date -> data da adoção
    status -> status da adoção

*/
@Entity
public class Adoption extends PanacheEntity {

    public Long animal_Id;
    public Long adopter_Id;

    @Column(name = "adoption_date") // "date" palavra reservada no banco
    public LocalDate date;

    public String status;
}