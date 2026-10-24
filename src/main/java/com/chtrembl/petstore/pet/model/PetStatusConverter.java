package com.chtrembl.petstore.pet.model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class PetStatusConverter implements AttributeConverter<Pet.Status, String> {

    @Override
    public String convertToDatabaseColumn(Pet.Status status) {
        return status == null ? null : status.getValue();
    }

    @Override
    public Pet.Status convertToEntityAttribute(String dbValue) {
        return dbValue == null ? null : Pet.Status.fromValue(dbValue);
    }
}
