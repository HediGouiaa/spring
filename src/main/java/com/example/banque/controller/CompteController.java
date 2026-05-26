package com.example.banque.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.banque.model.Client;
import com.example.banque.model.Compte;
import com.example.banque.model.Virement;
import com.example.banque.repository.ClientRepository;
import com.example.banque.repository.CompteRepository;
import com.example.banque.repository.VirementRepository;

@Controller
@RequestMapping("/comptes")
public class CompteController {

    private final CompteRepository compteRepository;
    private final ClientRepository clientRepository;
    private final VirementRepository virementRepository;

    public CompteController(CompteRepository compteRepository, ClientRepository clientRepository, VirementRepository virementRepository) {
        this.compteRepository = compteRepository;
        this.clientRepository = clientRepository;
        this.virementRepository = virementRepository;
    }

    @GetMapping
    public String list(@RequestParam(required = false) Long clientId, Model model) {
        if (clientId != null) {
            model.addAttribute("comptes", compteRepository.findByClientId(clientId));
            clientRepository.findById(clientId).ifPresent(client -> model.addAttribute("selectedClient", client));
        } else {
            model.addAttribute("comptes", compteRepository.findAll());
        }
        return "comptes";
    }

    @PostMapping("/save")
    @PreAuthorize("hasRole('ADMIN')")
    public String save(@RequestParam String rib,
                       @RequestParam double solde,
                       @RequestParam(required = false) Long clientId) {
        Compte compte = compteRepository.findById(rib).orElse(new Compte(rib, solde, null));
        compte.setSolde(solde);
        if (clientId != null) {
            Client client = clientRepository.findById(clientId).orElse(null);
            compte.setClient(client);
        }
        compteRepository.save(compte);
        return "redirect:/comptes";
    }

    @PostMapping("/delete")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseBody
    public ResponseEntity<?> delete(@RequestParam String rib) {
        compteRepository.deleteById(rib);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/virement")
    public String virementForm(@RequestParam(required = false) String ribSource, Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        
        if (!isAdmin && ribSource != null) {
            Compte compte = compteRepository.findById(ribSource).orElse(null);
            if (compte != null && compte.getClient() != null) {
                model.addAttribute("userComptes", compteRepository.findByClientId(compte.getClient().getId()));
                model.addAttribute("ribSource", ribSource);
            }
        } else if (isAdmin) {
            model.addAttribute("comptes", compteRepository.findAll());
        }
        
        model.addAttribute("allComptes", compteRepository.findAll());
        return "virement";
    }

    @PostMapping("/virement/execute")
    public String executeVirement(@RequestParam String ribSource,
                                  @RequestParam String ribDestination,
                                  @RequestParam double montant,
                                  @RequestParam(required = false) String description) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        Compte source = compteRepository.findById(ribSource).orElse(null);
        Compte destination = compteRepository.findById(ribDestination).orElse(null);

        if (source != null && destination != null && source.getSolde() >= montant) {
            if (!isAdmin && source.getClient() != null) {
                Client currentUserClient = source.getClient();
                if (!currentUserClient.getId().equals(source.getClient().getId())) {
                    return "redirect:/comptes?error=unauthorized";
                }
            }

            source.setSolde(source.getSolde() - montant);
            destination.setSolde(destination.getSolde() + montant);
            compteRepository.save(source);
            compteRepository.save(destination);

            Virement virement = new Virement(ribSource, ribDestination, montant, description);
            virementRepository.save(virement);

            return "redirect:/comptes/historique";
        }
        return "redirect:/comptes/virement?error=true";
    }

    @GetMapping("/historique")
    public String historique(@RequestParam(required = false) String rib, Model model) {
        if (rib != null) {
            model.addAttribute("virements", virementRepository.findByRibSourceOrRibDestinationOrderByDateVirementDesc(rib, rib));
            model.addAttribute("rib", rib);
        } else {
            model.addAttribute("virements", virementRepository.findAll());
        }
        return "historique";
    }
}
