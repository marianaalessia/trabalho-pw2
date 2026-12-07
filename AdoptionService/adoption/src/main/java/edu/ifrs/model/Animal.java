package edu.ifrs.model;

/* ANIMAIS DISPONÍVEIS PARA ADOÇÃO
    id -> id do animal
    name -> nome do animal
    species -> espécie do animal
    age -> idade do animal
    available -> se o animal está disponível para adoção
*/
public record Animal(Long id, String name, String species, Integer age, Boolean available) { 

}