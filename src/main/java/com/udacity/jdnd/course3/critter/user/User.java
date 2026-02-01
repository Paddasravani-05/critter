package com.udacity.jdnd.course3.critter.user;

import jakarta.persistence.*;
import org.hibernate.annotations.Nationalized;

/**
 * MappedSuperclass is used here to share common fields (id, name, phoneNumber) among different
 * user types (Customer, Employee) without needing a separate table for the base class.
 * This strategy simplifies the schema as we don't have polymorphic queries across all users,
 * but rather specific ones for customers and employees.
 */
@MappedSuperclass
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Nationalized
    private String name;

    private String phoneNumber;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
