package com.chtrembl.petstore.pet.service;

import com.chtrembl.petstore.pet.model.Pet;
import com.chtrembl.petstore.pet.repository.PetRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class PetService {

    private final PetRepository petRepository;

    public List<Pet> findPetsByStatus(List<String> statusStrings) {
        log.info("Finding pets with status: {}", statusStrings);

        List<Pet.Status> statuses = statusStrings.stream()
                .map(s -> {
                    try {
                        return Pet.Status.fromValue(s);
                    } catch (IllegalArgumentException e) {
                        log.warn("Unknown pet status value ignored: {}", s);
                        return null;
                    }
                })
                .filter(s -> s != null)
                .toList();

        return petRepository.findByStatusIn(statuses);
    }

    public Optional<Pet> findPetById(Long petId) {
        log.info("Finding pet with id: {}", petId);
        return petRepository.findById(petId);
    }

    public List<Pet> getAllPets() {
        log.info("Getting all pets");
        return petRepository.findAll();
    }

    public int getPetCount() {
        return (int) petRepository.count();
    }
}
