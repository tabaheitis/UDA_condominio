import java.io.Serializable;
import java.util.ArrayList;


public class Inquilino implements Serializable {

    private String nome;
    private String cognome;
    private String appartamento;
    private String telefono;
    private ArrayList<Contatore> contatori;


    public Inquilino(String nome, String cognome, String appartamento, String telefono) {
        this.nome = nome;
        this.cognome = cognome;
        this.appartamento = appartamento;
        this.telefono = telefono;
        this.contatori = new ArrayList<Contatore>();
    }


    public void aggiungiContatore(Contatore c) {
        contatori.add(c);
    }

    public double getCostoTotalePeriodo() {
        double totale = 0;
        for (int i = 0; i < contatori.size(); i++) {
            totale += contatori.get(i).getCostoPeriodo();
        }
        return totale;
    }

    public double getCostoTotaleAnnuale() {
        double totale = 0;
        for (int i = 0; i < contatori.size(); i++) {
            totale += contatori.get(i).getCostoAnnuale();
        }
        return totale;
    }

    public String toString() {
        return "Nome: " + nome + " " + cognome
                + " Appartamento: " + appartamento
                + " Telefono: " + telefono
                + " Costo TOTALE periodo: " + getCostoTotalePeriodo() + " euro"
                + " Costo TOTALE annuale: " + getCostoTotaleAnnuale() + " euro";
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public String getAppartamento() {
        return appartamento;
    }

    public String getTelefono() {
        return telefono;
    }

    public ArrayList<Contatore> getContatori() {
        return contatori;
    }
}
