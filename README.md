# Projet Banque (minimal)

Petit projet Spring Boot minimal montrant:

- Entités `Client(id, nom, prenom)` et `Compte(rib, solde)` (relation ManyToOne)
- Vues Thymeleaf avec Bootstrap 5
- Suppression via AJAX + jQuery + SweetAlert
- Autocomplete client via jQuery UI

Pour lancer:

```bash
mvn spring-boot:run
```

Accéder: http://localhost:8080/clients et http://localhost:8080/comptes
