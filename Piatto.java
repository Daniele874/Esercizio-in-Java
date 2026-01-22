public class Piatto {
    
    private String nome;
    private String tipo;
    private double voto;
    
    public Piatto(String nome, String tipo, double voto) {
        this.nome = nome;
        this.tipo = tipo;
        this.voto = voto;
    }

    public String getNome() {
        return nome;
    }
    public String getTipo() {
        return tipo;
    }
    public double getVoto() {
        return voto;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public void setVoto(double voto) {
        this.voto = voto;
    }
}
