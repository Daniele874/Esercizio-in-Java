import java.time.LocalDate;
import java.util.ArrayList;

public class Puntata {
    
    private String nome;
    private LocalDate data;
    private int durata;
    private String codice;
    private ArrayList<Concorrente> concorrenti;
    private Concorrente eliminato;
    private Talent t;

    public Puntata(String nome, LocalDate data, int durata, String codice, Concorrente eliminato, Talent t) {
        this.nome = nome;
        this.data = data;
        this.durata = durata;
        this.codice = codice;
        concorrenti = new ArrayList<>();
        this.eliminato = eliminato;
        this.t = t;
        rimuoviConcorrente();
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public LocalDate getData() {
        return data;
    }
    public void setData(LocalDate data) {
        this.data = data;
    }
    public int getDurata() {
        return durata;
    }
    public void setDurata(int durata) {
        this.durata = durata;
    }
    public String getCodice() {
        return codice;
    }
    public void setCodice(String codice) {
        this.codice = codice;
    }
    public ArrayList<Concorrente> getConcorrenti() {
        return concorrenti;
    }
    public void setConcorrenti(ArrayList<Concorrente> concorrenti) {
        this.concorrenti = concorrenti;
    }
    
    public void rimuoviConcorrente()
    {
        for (Concorrente c : t.getConcorrentiRimasti()) {
            if(c.equals(eliminato))
                t.getConcorrentiRimasti().remove(c);
        }
    }

    public boolean addConcorrente(Concorrente c){
        for (Concorrente concorrente : concorrenti) {
            if (concorrente.equals(c)) {
                concorrenti.remove(c);
                return true;
            }
        }
        return false;
    }

    public Concorrente cercaConcorrenteEliminato(Puntata p){
        return this.eliminato;
    }

    public Concorrente concorrenteConPiuPiatti(){
        int index = 0;
        for (int i = 1; i < concorrenti.size(); i++) {
            if (concorrenti.get(i).getPiatti().size() > concorrenti.get(index).getPiatti().size()) {
                index = i;
            }
        }
        return concorrenti.get(index);
    }
     
    public String toString() {
        return "Puntata [nome=" + nome + ", data=" + data + ", durata=" + durata + ", codice=" + codice + ", eliminato="
                + eliminato + "]";
    }

    public int nPiattiByIntervallo(int inizio, int fine){
        int cnt = 0;
        for (Concorrente concorrente : concorrenti) {
            for(Piatto p : concorrente.getPiatti()) {
                if (p.getVoto() <= fine && p.getVoto() >= inizio) {
                    cnt++; 
                }
            }
        }
        return cnt;
    }

    public int nConcorrentiByIntervallo(int inizio, int fine) {
    int cnt = 0;
    for (Concorrente concorrente : concorrenti) {
        boolean trovato = false;
        for (Piatto p : concorrente.getPiatti()) {
            if (p.getVoto() >= inizio && p.getVoto() <= fine) {
                trovato = true;
                break; 
            }
        }
        if (trovato) {
            cnt++;
        }
    }
    return cnt;
}


}


