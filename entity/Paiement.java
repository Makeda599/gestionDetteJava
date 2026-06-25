package entity;

public class Paiement {

    private String date;
    private double montant;

    public Paiement(String date,double montant){
        this.date = date;
        this.montant = montant;
    }

    public String getDate(){
        return this.date;
    }
    public Double getMontant(){
        return this.montant;
    }

    public void setDate(String date){
         this.date = date;
    }

    public void setMontant(double montant){
       this.montant = montant;
    }

    
}
