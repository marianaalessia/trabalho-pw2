package edu.ifrs.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

/* ADOTANTE

    id -> id do adotante (PanacheEntity)
    name -> nome do adotante
    email -> email do adotante
    phone -> contato do adotante

*/
@Entity
public class Adopter extends PanacheEntity {

    public String name;
    public String email;
    public String phone;
}