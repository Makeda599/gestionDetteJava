package repository;
import entity.Paiement;
import java.util.List;
import java.util.ArrayList;
public class PaiementRepository {
    private List<Paiement> listePaiements = new ArrayList<>();

       public void ajouterPaiement(Paiement paie) {
    this.listePaiements.add(paie);
    }

    public List<Paiement> getListePaiements() {
        return this.listePaiements;
    }
}
