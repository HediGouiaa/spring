package com.example.banque.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.banque.model.Compte;

@Repository
public interface CompteRepository extends JpaRepository<Compte, String> {
    List<Compte> findByClientId(Long clientId);
}
