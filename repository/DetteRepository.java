package repository;
import entity.Dette;
import java.util.List;
import java.util.ArrayList;
public class DetteRepository {
    
    private List<Dette> tabDettes = new ArrayList<>();

    public void ajoutDette(Dette d){
        tabDettes.add(d);
    }

    public List<Dette> getAllDettes(){
        return this.tabDettes;
    }
}
