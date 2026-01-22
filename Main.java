import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        
        // Creo il Talent
        Talent talent = new Talent("MasterChef AI Edition");

        // Inizializzo le liste concorrenti rimasti e totali (altrimenti sono null)
        talent.setPuntate(new java.util.ArrayList<>());
        talent.setConcorrentiTotali(new java.util.ArrayList<>());
        talent.setConcorrentiRimasti(new java.util.ArrayList<>());

        // Creo alcuni concorrenti
        Concorrente c1 = new Concorrente("Mario", "Rossi", 1990, "Pasticceria", talent);
        Concorrente c2 = new Concorrente("Luca", "Bianchi", 1985, "Cucina Italiana", talent);
        Concorrente c3 = new Concorrente("Anna", "Verdi", 1992, "Cucina Giapponese", talent);

        // Aggiungo piatti ai concorrenti
        c1.getPiatti().add(new Piatto("Tiramisù", "Dolce", 9));
        c1.getPiatti().add(new Piatto("Cheesecake", "Dolce", 8));

        c2.getPiatti().add(new Piatto("Lasagna", "Primo", 7));
        c2.getPiatti().add(new Piatto("Carbonara", "Primo", 9));

        c3.getPiatti().add(new Piatto("Sushi", "Secondo", 10));
        c3.getPiatti().add(new Piatto("Ramen", "Primo", 8));

        // Creo una puntata e elimino un concorrente
        Puntata puntata1 = new Puntata("Puntata 1", LocalDate.of(2025, 12, 12), 90, "EP01", c2, talent);
        puntata1.getConcorrenti().add(c1);
        puntata1.getConcorrenti().add(c2);
        puntata1.getConcorrenti().add(c3);

        talent.getPuntate().add(puntata1);

        // Stampo informazioni
        System.out.println(puntata1);
        System.out.println("Concorrente eliminato: " + puntata1.cercaConcorrenteEliminato(puntata1).getNome());
        System.out.println("Concorrente con più piatti: " + puntata1.concorrenteConPiuPiatti().getNome());
        System.out.println("Numero piatti con voto tra 8 e 10: " + puntata1.nPiattiByIntervallo(8, 10));
        System.out.println("Numero concorrenti con almeno un piatto tra 8 e 10: " + puntata1.nConcorrentiByIntervallo(8, 10));
    }
}