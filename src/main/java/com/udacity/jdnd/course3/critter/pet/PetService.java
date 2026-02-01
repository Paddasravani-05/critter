package com.udacity.jdnd.course3.critter.pet;

import com.udacity.jdnd.course3.critter.user.Customer;
import com.udacity.jdnd.course3.critter.user.CustomerService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class PetService {
    @Autowired
    private PetRepository petRepository;

    @Autowired
    private CustomerService customerService;

    public Pet getPet(long petId) {
        return petRepository.findById(petId).orElseThrow(() -> new RuntimeException("Pet not found"));
    }

    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    public Pet savePet(Pet pet) {
        Pet savedPet = petRepository.save(pet);
        Customer customer = savedPet.getCustomer();
        if (customer != null) {
            customer.addAPet(savedPet);
            customerService.saveCustomer(customer);
        }
        return savedPet;
    }

    public List<Pet> getPetsByOwner(long customerId) {
        return petRepository.findAllByCustomerId(customerId);
    }

    public List<Pet> getPetsByIds(List<Long> petIds) {
        return petRepository.findAllById(petIds);
    }
}
