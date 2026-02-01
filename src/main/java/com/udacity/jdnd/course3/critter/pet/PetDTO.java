
package com.udacity.jdnd.course3.critter.pet;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSetter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;


/**
 * Represents the form that pet request and response data takes. Does not map
 * to the database directly.
 */

public class PetDTO {
    private long id;
    private PetType type;
    private String name;
    private long ownerId;

    private LocalDateTime birthDate;


    private String notes;

    public PetType getType() {
        return type;
    }

    public void setType(PetType type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(long ownerId) {
        this.ownerId = ownerId;
    }

    public LocalDateTime getBirthDate() {
        return birthDate;
    }

    @JsonIgnore
    public void setBirthDate(LocalDateTime birthDate) {
        this.birthDate = birthDate;
    }

    @JsonSetter("birthDate")
    public void setBirthDate(String birthDate) {
        if (birthDate == null) {
            return;
        }
        try {
            this.birthDate = OffsetDateTime.parse(birthDate).toLocalDateTime();
        } catch (DateTimeParseException e1) {
            try {
                this.birthDate = LocalDateTime.parse(birthDate);
            } catch (DateTimeParseException e2) {
                this.birthDate = LocalDate.parse(birthDate).atStartOfDay();
            }
        }
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
