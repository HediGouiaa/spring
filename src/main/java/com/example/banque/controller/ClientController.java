package com.example.banque.controller;

import com.example.banque.model.Client;
import com.example.banque.repository.ClientRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/clients")
public class ClientController {

    private final ClientRepository clientRepository;

    public ClientController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("clients", clientRepository.findAll());
        return "clients";
    }

    @PostMapping("/save")
    @PreAuthorize("hasRole('ADMIN')")
    public String save(@RequestParam(required = false) Long id,
                       @RequestParam String nom,
                       @RequestParam String prenom) {
        Client c = (id == null) ? new Client() : clientRepository.findById(id).orElse(new Client());
        c.setNom(nom);
        c.setPrenom(prenom);
        clientRepository.save(c);
        return "redirect:/clients";
    }

    @PostMapping("/delete")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseBody
    public ResponseEntity<?> delete(@RequestParam Long id) {
        clientRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/search")
    @ResponseBody
    public List<Client> search(@RequestParam String term) {
        return clientRepository.findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(term, term);
    }
}
