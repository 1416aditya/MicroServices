package com.heg.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.heg.model.PassRegistry;

@Repository
public interface PassRegistryRepository extends JpaRepository<PassRegistry, Long> {
    
    
}