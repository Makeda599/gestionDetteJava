package entity;

import java.util.List;
import java.util.ArrayList;

public class Client {
    private String nom;
    private String telephone;
    private String adresse;
    private List<Dette> listeDette = new ArrayList<>();

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getTelephone() {
        return this.telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getAdresse() {
        return this.adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public Client(String nom, String telephone,String adresse) {
        this.nom = nom;
        this.telephone = telephone;
        this.adresse = adresse;

    }

    public void ajoutDette(Dette dette) {
        this.listeDette.add(dette);
    }

    public List<Dette> getListeDette() {
        return this.listeDette;
    }

    // public Client rechercherClientParTel(String tel){
    //     if(this.telephone == tel){
    //         return true;
    //     }
    // }
}
