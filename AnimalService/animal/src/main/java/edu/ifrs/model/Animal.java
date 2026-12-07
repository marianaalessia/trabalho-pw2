package edu.ifrs.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

/* ANIMAIS DISPONÍVEIS PARA ADOÇÃO

    id -> id do animal (PanacheEntity)
    name -> nome do animal
    species -> espécie do animal
    age -> idade do animal
    available -> se o animal está disponível para adoção

*/
@Entity
public class Animal extends PanacheEntity {

    public String name;
    public String species;
    public Integer age;
    public Boolean available;
}