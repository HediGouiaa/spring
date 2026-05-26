package com.example.banque.repository;

import com.example.banque.model.Virement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VirementRepository extends JpaRepository<Virement, Long> {
    List<Virement> findByRibSourceOrRibDestinationOrderByDateVirementDesc(String ribSource, String ribDestination);
}
