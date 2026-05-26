package com.example.banque.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Virement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String ribSource;
    
    @Column(nullable = false)
    private String ribDestination;
    
    @Column(nullable = false)
    private double montant;
    
    @Column(nullable = false)
    private LocalDateTime dateVirement;
    
    private String description;

    public Virement() {}

    public Virement(String ribSource, String ribDestination, double montant, String description) {
        this.ribSource = ribSource;
        this.ribDestination = ribDestination;
        this.montant = montant;
        this.dateVirement = LocalDateTime.now();
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRibSource() { return ribSource; }
    public void setRibSource(String ribSource) { this.ribSource = ribSource; }
    public String getRibDestination() { return ribDestination; }
    public void setRibDestination(String ribDestination) { this.ribDestination = ribDestination; }
    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }
    public LocalDateTime getDateVirement() { return dateVirement; }
    public void setDateVirement(LocalDateTime dateVirement) { this.dateVirement = dateVirement; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
