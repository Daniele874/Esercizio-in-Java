import java.util.ArrayList;

public class Concorrente {
    private String nome;
    private String cognome;
    private int annoNascita;
    private String specializzazione;
    private ArrayList<Piatto> piatti;
    private Talent t;

    public Concorrente(String nome, String cognome, int annoNascita, String specializzazione, Talent t) {
        this.nome = nome;
        this.cognome = cognome;
        this.annoNascita = annoNascita;
        this.specializzazione = specializzazione;
        piatti = new ArrayList<>();
        this.t = t;
        t.getConcorrentiTotali().add(this);
        t.getConcorrentiRimasti().add(this);
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCognome() {
        return cognome;
    }
    public void setCognome(String cognome) {
        this.cognome = cognome;
    }
    public int getAnnoNascita() {
        return annoNascita;
    }
    public void setAnnoNascita(int annoNascita) {
        this.annoNascita = annoNascita;
    }
    public String getSpecializzazione() {
        return specializzazione;
    }
    public void setSpecializzazione(String specializzazione) {
        this.specializzazione = specializzazione;
    }
    public ArrayList<Piatto> getPiatti() {
        return piatti;
    }
    public void setPiatti(ArrayList<Piatto> piatti) {
        this.piatti = piatti;
    }

    
    
}
