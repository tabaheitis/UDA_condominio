import java.io.*;
import java.util.ArrayList;

public class GestioneCondominio implements Serializable {

    private String nomeFile;
    private ArrayList<Inquilino> inquilini;


    public GestioneCondominio(String nomeFile) {
        this.nomeFile = nomeFile;
        this.inquilini = new ArrayList<Inquilino>();
        caricaFile();
    }

    public void AggiungiInquilino(Inquilino inq) {
        inquilini.add(inq);
    }

    public Inquilino CercaPerCognome(String cognome) {
        for (int i = 0; i < inquilini.size(); i++) {
            if (inquilini.get(i).getCognome().equals(cognome)) {
                return inquilini.get(i);
            }
        }
        return null;
    }

    public void CancellaInquilino(int i) {
        inquilini.remove(i);
    }

    public double getCostoAnnualeCondominio() {
        double costoTotale = 0;
        for (int i = 0; i < inquilini.size(); i++) {
            costoTotale += inquilini.get(i).getCostoTotaleAnnuale();
        }
        return costoTotale;
    }

    public ArrayList<Inquilino> getLista() {
        return inquilini;
    }

    public void salvaFile() {
        try {
            FileOutputStream fos = new FileOutputStream(nomeFile);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(inquilini);
            oos.close();
        } catch (IOException e) {
            System.out.println("Errore nel salvataggio: " + e.getMessage());
        }
    }

    public void caricaFile() {
        File file = new File(nomeFile);
        if (!file.exists()) {
            return;
        }
        try {
            FileInputStream fis = new FileInputStream(nomeFile);
            ObjectInputStream ois = new ObjectInputStream(fis);
            inquilini = (ArrayList<Inquilino>) ois.readObject();
            ois.close();
        } catch (IOException e) {
            System.out.println("Errore nella lettura del file: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Formato file non valido: " + e.getMessage());
        }
    }
}