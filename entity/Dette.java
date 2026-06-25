package entity;
import java.util.List;
import java.util.ArrayList;


public class Dette {
    
    private String date;
    private double montantDette;
    private List<Paiement> listePaiements = new ArrayList<>();

    public double montantPaye(){
        double somme = 0;
        for(Paiement Paie : listePaiements){
            somme += Paie.getMontant();
        }
        return somme;
    }

    public double montantRestant(){
        double montantRest =this.montantDette - montantPaye();
        return montantRest;
    }

    public Dette(String date,double montantDette){
        this.date = date;
        this.montantDette = montantDette;
    }

    public String getDate(){
        return this.date;
    }
    public double getMontantDette(){
        return this.montantDette;
    }

    public void setDate(String date){
        this.date = date;
    }
    public void setmontantDette(double montantDette){
        this.montantDette = montantDette;
    }

    public void ajouterPaiement(Paiement paie) {
    this.listePaiements.add(paie);
    }

    public List<Paiement> getListePaiements() {
        return this.listePaiements;
    }
}
