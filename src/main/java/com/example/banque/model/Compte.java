package com.example.banque.model;

import jakarta.persistence.*;

@Entity
public class Compte {
    @Id
    private String rib;
    private double solde;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    public Compte() {}

    public Compte(String rib, double solde, Client client) {
        this.rib = rib;
        this.solde = solde;
        this.client = client;
    }

    public String getRib() { return rib; }
    public void setRib(String rib) { this.rib = rib; }
    public double getSolde() { return solde; }
    public void setSolde(double solde) { this.solde = solde; }
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
}
