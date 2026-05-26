package com.woop.backend.soap;

import com.woop.backend.model.Commande;
import com.woop.backend.model.MenuItem;
import com.woop.backend.model.Restaurant;
import com.woop.backend.repository.CommandeRepository;
import com.woop.backend.repository.MenuItemRepository;
import com.woop.backend.repository.RestaurantRepository;
import jakarta.jws.WebService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@WebService(
    endpointInterface = "com.woop.backend.soap.CommandeSoapService",
    serviceName = "CommandeService",
    targetNamespace = "http://woop.com/soap/commande"
)
public class CommandeSoapServiceImpl implements CommandeSoapService {

    @Autowired private CommandeRepository commandeRepo;
    @Autowired private RestaurantRepository restaurantRepo;
    @Autowired private MenuItemRepository menuItemRepo;

    @Override
    public Commande passerCommande(String clientNom, String clientTelephone,
                                   String adresseLivraison, Double latitudeLivraison,
                                   Double longitudeLivraison, Long restaurantId,
                                   List<Long> menuItemIds) {

        Restaurant restaurant = restaurantRepo.findById(restaurantId)
            .orElseThrow(() -> new RuntimeException("Restaurant introuvable"));

        // Calcul du montant total
        double total = menuItemIds.stream()
            .map(id -> menuItemRepo.findById(id).orElse(null))
            .filter(item -> item != null)
            .mapToDouble(MenuItem::getPrix)
            .sum();

        Commande commande = new Commande();
        commande.setClientNom(clientNom);
        commande.setClientTelephone(clientTelephone);
        commande.setAdresseLivraison(adresseLivraison);
        commande.setLatitudeLivraison(latitudeLivraison);
        commande.setLongitudeLivraison(longitudeLivraison);
        commande.setRestaurant(restaurant);
        commande.setMenuItemIds(menuItemIds);
        commande.setMontantTotal(total);
        commande.setStatut("EN_ATTENTE");

        return commandeRepo.save(commande);
    }

    @Override
    public Commande getCommandeById(Long id) {
        return commandeRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Commande introuvable : " + id));
    }

    @Override
    public List<Commande> getCommandesByClient(String telephone) {
        return commandeRepo.findByClientTelephone(telephone);
    }

    @Override
    public Commande updateStatutCommande(Long commandeId, String nouveauStatut) {
        Commande commande = commandeRepo.findById(commandeId)
            .orElseThrow(() -> new RuntimeException("Commande introuvable"));
        commande.setStatut(nouveauStatut);
        return commandeRepo.save(commande);
    }

    @Override
    public boolean annulerCommande(Long commandeId) {
        Commande commande = commandeRepo.findById(commandeId)
            .orElseThrow(() -> new RuntimeException("Commande introuvable"));
        if ("EN_ATTENTE".equals(commande.getStatut()) || "PAYEE".equals(commande.getStatut())) {
            commande.setStatut("ANNULEE");
            commandeRepo.save(commande);
            return true;
        }
        return false;
    }
}
