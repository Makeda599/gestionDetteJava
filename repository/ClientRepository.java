package repository;
import entity.Client;
import java.util.List;
import java.util.ArrayList;
public class ClientRepository {
    
    private List<Client> tabClients = new ArrayList<>();

    public void ajoutClient(Client c){
        tabClients.add(c);
    }

    public List<Client> getAllClients(){
        return this.tabClients;
    }

    public Client rechercheTelByClient(String tel){
        for(Client cl : tabClients){
            if(cl.getTelephone().equals(tel)){
                return cl;
            }
        }
        return null;
    }
}
