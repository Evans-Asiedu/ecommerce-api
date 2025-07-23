package com.example.ecommerce_api.repositories;

import com.example.ecommerce_api.entities.Profile;
import org.springframework.data.repository.CrudRepository;

public interface ProfileRepository extends CrudRepository<Profile, Long> {
}
