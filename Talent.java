import java.util.ArrayList;

public class Talent {

    private String nome;
    private ArrayList<Puntata> puntate;
    private ArrayList<Concorrente> concorrentiRimasti;
    private ArrayList<Concorrente> concorrentiTotali;

    public Talent(String nome){
        this.nome = nome;
        puntate = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public ArrayList<Puntata> getPuntate() {
        return puntate;
    }
    public void setPuntate(ArrayList<Puntata> puntate) {
        this.puntate = puntate;
    }
    public ArrayList<Concorrente> getConcorrentiRimasti() {
        return concorrentiRimasti;
    }
    public ArrayList<Concorrente> getConcorrentiTotali() {
        return concorrentiTotali;
    }

    public void setConcorrentiRimasti(ArrayList<Concorrente> concorrentiRimasti) {
        this.concorrentiRimasti = concorrentiRimasti;
    }
    public void setConcorrentiTotali(ArrayList<Concorrente> concorrentiTotali) {
        this.concorrentiTotali = concorrentiTotali;
    }
    
    public void rimuoviConcorrente(){
        for (Puntata p : puntate) {
            concorrentiRimasti.remove(p.getConcorrenti().get(-1));
        }
    }
    
     public boolean addPuntata(Puntata p){
        for (Puntata puntata : puntate) {
            if (puntata.equals(p)) {
                puntate.remove(p);
                return true;
            }
        }
        return false;
    }
}

