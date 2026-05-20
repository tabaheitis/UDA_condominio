import java.io.Serializable;

public class Contatore implements Serializable {

    private String tipo;
    private double letturaAttuale;
    private double letturaPrecedente;
    private String unita;
    private double prezzoUnitario;

    public Contatore(String tipo, double letturaAttuale, double letturaPrecedente, String unita, double prezzoUnitario) {
        this.tipo = tipo;
        this.letturaAttuale = letturaAttuale;
        this.letturaPrecedente = letturaPrecedente;
        this.unita = unita;
        this.prezzoUnitario = prezzoUnitario;
    }

    public double getConsumo() {
        return letturaAttuale - letturaPrecedente;
    }

 
    public double getCostoPeriodo() {
        return getConsumo() * prezzoUnitario;
    }


    public double getCostoAnnuale() {
        return getCostoPeriodo() * 12;
    }

    public String getTipo() { return tipo; }
    public double getLetturaAttuale() { return letturaAttuale; }
    public double getLetturaPrecedente() { return letturaPrecedente; }
    public String getUnita() { return unita; }
    public double getPrezzoUnitario() { return prezzoUnitario; }
    public void setLetturaAttuale(double letturaAttuale) { this.letturaAttuale = letturaAttuale; }

    public String toString() {
        return "  Contatore " + tipo +
                "  Lettura attuale: " + letturaAttuale + " " + unita +
                "  Lettura precedente: " + letturaPrecedente + " " + unita +
                "  Consumo: " + getConsumo() + " " + unita;
    }
}