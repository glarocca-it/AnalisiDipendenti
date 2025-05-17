public class Dipendente {

    public enum Dipartimento {
        HR, IT, FINANCE, SALES
    }

   private String nome;
   private int eta;
   private double stipendio;
   private Dipartimento dipartimento;

    public Dipendente(String nome, int eta, double stipendio, Dipartimento dipartimento) {
        this.nome = nome;
        this.eta = eta;
        this.stipendio = stipendio;
        this.dipartimento = dipartimento;
    }

    public Dipendente(String nome) {
        this(nome, 0, 0.0, Dipartimento.HR);
    }

    public Dipartimento getDipartimento() {
        return dipartimento;
    }
    public String getNome() {
        return nome;
    }
    public double getStipendio() {
        return stipendio;
    }

    public int getEta() {
        return eta;
    }


    @Override
    public String toString() {
        return nome + " - " + eta + " - Dipartimento: " + dipartimento + " - " + stipendio + "\n";
    }
}
