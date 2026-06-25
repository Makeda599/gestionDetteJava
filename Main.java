import service.ClientService;
import views.ClientView;

public class Main {
    public static void main(String[] args) {
        ClientService clientService = new ClientService();
        
        ClientView clientView = new ClientView(clientService);
                clientView.afficherMenu();
    }
}