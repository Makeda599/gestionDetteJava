package service;
import java.util.List;
import java.util.ArrayList;
import entity.Client;
import entity.Dette;
import repository.ClientRepository;
import repository.DetteRepository;
public class ClientService {
    private ClientRepository clientRepo = new ClientRepository(); 
    private DetteRepository detteRepo = new DetteRepository(); 
    private repository.PaiementRepository paiementRepo = new repository.PaiementRepository();
   
    public void ajoutClient(Client c){
        Client verif = clientRepo.rechercheTelByClient(c.getTelephone());

        if(verif == null){
            clientRepo.getAllClients().add(c);
        }
    }

    public boolean ajoutDetteClient(String tel ,Dette d){
        Client client = clientRepo.rechercheTelByClient(tel);
        if(client != null){
            client.ajoutDette(d);
            detteRepo.ajoutDette(d);
            return true;
        }
        return false;
    }

    public List<Dette> listeDetteByClient(String tel){
        Client client = clientRepo.rechercheTelByClient(tel);
        if(client != null){
           return client.getListeDette();
        }
        return null;

    }

    public double getMontantTotalDuParClient(String tel) {
    Client client = clientRepo.rechercheTelByClient(tel);
    double totalDu = 0;

    if (client != null) {
        for (Dette d : client.getListeDette()) {
            totalDu += d.montantRestant(); 
        }
    }
    return totalDu; 
}



public boolean enregistrerPaiementDette(String tel, int indexDette, entity.Paiement p) {
    Client client = clientRepo.rechercheTelByClient(tel);
    
    if (client != null) {
        List<Dette> dettes = client.getListeDette();
        
        if (indexDette >= 0 && indexDette < dettes.size()) {
            Dette detteChoisie = dettes.get(indexDette);
            detteChoisie.ajouterPaiement(p);
            paiementRepo.ajouterPaiement(p);
            
            return true;
        }
    }
    return false;
}

public List<entity.Paiement> obtenirPaiementsDetteClient(String tel, int indexDette) {
    Client client = clientRepo.rechercheTelByClient(tel);
    
    if (client != null) {
        List<Dette> dettes = client.getListeDette();
        
        if (indexDette >= 0 && indexDette < dettes.size()) {
            Dette detteChoisie = dettes.get(indexDette);
            return detteChoisie.getListePaiements();
        }
    }
    return null; 
}

public List<Client> obtenirTousLesClients() {
    return clientRepo.getAllClients();
}
}
