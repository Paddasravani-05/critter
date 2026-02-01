package com.udacity.jdnd.course3.critter.user;

import com.udacity.jdnd.course3.critter.pet.Pet;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
import org.hibernate.annotations.Nationalized;

import java.util.ArrayList;
import java.util.List;

/**
 * Customer inherits from User using the MappedSuperclass strategy.
 * Each customer has their own record in the customer table, inheriting the common User fields.
 */
@Entity
public class Customer extends User {

    @Nationalized
    @Column(length = 1000)
    private String notes;

    @OneToMany(mappedBy = "customer")
    private List<Pet> pets=new ArrayList<Pet>();

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }

    public void addAPet(Pet pet){pets.add(pet);}
}
