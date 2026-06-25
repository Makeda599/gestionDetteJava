package views;

import entity.Client;
import entity.Dette;
import entity.Paiement;
import service.ClientService;
import java.util.Scanner;
import java.util.List;

public class ClientView {
    private ClientService clientService;
    private Scanner monScanner = new Scanner(System.in);

    public ClientView(ClientService clientService) {
        this.clientService = clientService;
    }

    public void afficherMenu() {
        int choix = 0;

        do {
            System.out.println("\n======================================");
            System.out.println("   GESTRON DETTES    ");
            System.out.println("======================================");
            System.out.println("1. Ajouter un client");
            System.out.println("2. Afficher les clients");
            System.out.println("3. Ajouter une Dette à un client");
            System.out.println("4. Lister les dettes d'un client");
            System.out.println("5. Montant total dû par client");
            System.out.println("6. Enregistrer un Paiement pour une dette");
            System.out.println("7. Lister les Paiements d'une dette");
            System.out.println("8. Quitter");
            System.out.print("Votre choix : ");
            
            choix = monScanner.nextInt();
            monScanner.nextLine(); 
            switch (choix) {
                case 1:
                    System.out.println("\n--- 1. AJOUTER UN CLIENT ---");
                    System.out.print("Nom : ");
                    String nom = monScanner.nextLine();
                    System.out.print("Téléphone : ");
                    String tel = monScanner.nextLine();
                    System.out.print("Adresse : ");
                    String adresse = monScanner.nextLine();

                    Client nouveauClient = new Client(nom, tel, adresse);
                    clientService.ajoutClient(nouveauClient);
                    System.out.println("Opération effectuée .");
                    break;

                case 2:
                    System.out.println("\n--- 2. LISTE DES CLIENTS ---");
                    List<Client> clients = clientService.obtenirTousLesClients();
                    if (clients == null || clients.isEmpty()) {
                        System.out.println("Aucun client enregistré pour le moment.");
                    } else {
                        for (Client cl : clients) {
                            System.out.println("Nom : " + cl.getNom() + " | Tel : " + cl.getTelephone() + " | Adresse : " + cl.getAdresse());
                        }
                    }
                    break;

                case 3:
                    System.out.println("\n--- 3. AJOUTER UNE DETTE ---");
                    System.out.print("Entrez le téléphone du client : ");
                    String telClientDette = monScanner.nextLine();
                    System.out.print("Date de la dette (JJ/MM/AAAA) : ");
                    String dateDette = monScanner.nextLine();
                    System.out.print("Montant de la dette : ");
                    double montantDette = monScanner.nextDouble();
                    monScanner.nextLine(); 

                    Dette nouvelleDette = new Dette(dateDette, montantDette);
                    boolean detteOk = clientService.ajoutDetteClient(telClientDette, nouvelleDette);

                    if (detteOk) {
                        System.out.println("Succès : La dette a bien été ajoutée au client.");
                    } else {
                        System.out.println("Erreur : Aucun client trouvé avec ce numéro.");
                    }
                    break;

                case 4:
                    System.out.println("\n--- 4. LISTER LES DETTES D'UN CLIENT ---");
                    System.out.print("Entrez le téléphone du client : ");
                    String telList = monScanner.nextLine();

                    List<Dette> dettesDuClient = clientService.listeDetteByClient(telList);

                    if (dettesDuClient == null) {
                        System.out.println("Erreur : Aucun client trouvé avec ce numéro.");
                    } else if (dettesDuClient.isEmpty()) {
                        System.out.println("Ce client n'a aucune dette enregistrée.");
                    } else {
                        System.out.println("Dettes du client :");
                        for (Dette d : dettesDuClient) {
                            System.out.println("- Date : " + d.getDate() + " | Montant Initial : " + d.getMontantDette() + " F");
                        }
                    }
                    break;

                case 5:
                    System.out.println("\n--- 5. MONTANT TOTAL DÛ PAR CLIENT ---");
                    System.out.print("Entrez le téléphone du client : ");
                    String telMontant = monScanner.nextLine();

                    if (clientService.listeDetteByClient(telMontant) == null) {
                        System.out.println("Erreur : Aucun client trouvé avec ce numéro.");
                    } else {
                        double totalDu = clientService.getMontantTotalDuParClient(telMontant);
                        System.out.println("Le montant total restant dû par ce client est de : " + totalDu + " F");
                    }
                    break;

                case 6:
                    System.out.println("\n--- 6. ENREGISTRER UN PAIEMENT ---");
                    System.out.print("Entrez le téléphone du client : ");
                    String telPaie = monScanner.nextLine();

                    List<Dette> dettesPourPaiement = clientService.listeDetteByClient(telPaie);

                    if (dettesPourPaiement == null) {
                        System.out.println("Erreur : Aucun client trouvé.");
                    } else if (dettesPourPaiement.isEmpty()) {
                        System.out.println("Ce client n'a aucune dette active.");
                    } else {
                        System.out.println("Sélectionnez la dette à payer :");
                        for (int i = 0; i < dettesPourPaiement.size(); i++) {
                            Dette d = dettesPourPaiement.get(i);
                            System.out.println(i + ") Date : " + d.getDate() + " | Montant : " + d.getMontantDette() + " F");
                        }
                        System.out.print("Votre choix (numéro de l'index) : ");
                        int indexDette = monScanner.nextInt();
                        
                        System.out.print("Montant à verser : ");
                        double montantVersé = monScanner.nextDouble();
                        monScanner.nextLine(); 
                        System.out.print("Date du versement (JJ/MM/AAAA) : ");
                        String datePaie = monScanner.nextLine();

                        Paiement nouveauPaiement = new Paiement(datePaie, montantVersé);
                        boolean paieOk = clientService.enregistrerPaiementDette(telPaie, indexDette, nouveauPaiement);

                        if (paieOk) {
                            System.out.println("Succès : Le paiement a bien été enregistré !");
                        } else {
                            System.out.println("Erreur : Index invalide, opération annulée.");
                        }
                    }
                    break;

                case 7:
                    System.out.println("\n--- 7. LISTER LES PAIEMENTS D'UNE DETTE ---");
                    System.out.print("Entrez le téléphone du client : ");
                    String telListPaie = monScanner.nextLine();

                    List<Dette> dettesPourListePaie = clientService.listeDetteByClient(telListPaie);

                    if (dettesPourListePaie == null) {
                        System.out.println("Erreur : Aucun client trouvé.");
                    } else if (dettesPourListePaie.isEmpty()) {
                        System.out.println("Ce client n'a pas de dettes.");
                    } else {
                        System.out.println("Sélectionnez la dette pour voir son historique :");
                        for (int i = 0; i < dettesPourListePaie.size(); i++) {
                            Dette d = dettesPourListePaie.get(i);
                            System.out.println(i + ") Date : " + d.getDate() + " | Montant : " + d.getMontantDette() + " F");
                        }
                        System.out.print("Votre choix : ");
                        int indexDetteChoisie = monScanner.nextInt();
                        monScanner.nextLine(); 

                        List<Paiement> paiements = clientService.obtenirPaiementsDetteClient(telListPaie, indexDetteChoisie);

                        if (paiements == null) {
                            System.out.println("Erreur : Choix de dette invalide.");
                        } else if (paiements.isEmpty()) {
                            System.out.println("Aucun versement n'a encore été fait pour cette dette.");
                        } else {
                            System.out.println("Historique des versements :");
                            for (Paiement p : paiements) {
                                System.out.println("- Date : " + p.getDate() + " | Montant : " + p.getMontant() + " F");
                            }
                        }
                    }
                    break;

                case 8:
                    System.out.println("Fermeture du programme. À bientôt !");
                    break;

                default:
                    System.out.println("Option incorrecte, veuillez recommencer.");
            }
        }while (choix != 8);
    }
}