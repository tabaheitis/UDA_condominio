import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        GestioneCondominio gestione = new GestioneCondominio("condominio.dat");

        boolean c = true;

        while (c) {
            System.out.println("\n MENU CONDOMINIO ");
            System.out.println("1. Aggiungi inquilino");
            System.out.println("2. Visualizza singolo inquilino");
            System.out.println("3. Visualizza lista inquilini");
            System.out.println("4. Cancella inquilino");
            System.out.println("5. Costo annuale condominio");
            System.out.println("6. Esci");
            System.out.print("Scelta: ");

            int scelta = input.nextInt();
            input.nextLine();

            switch (scelta) {

                case 1:
                    System.out.println("\n Nuovo Inquilino");
                    System.out.print("Nome: ");
                    String nome = input.nextLine();
                    System.out.print("Cognome: ");
                    String cognome = input.nextLine();
                    System.out.print("Appartamento: ");
                    String appartamento = input.nextLine();
                    System.out.print("Telefono: ");
                    String telefono = input.nextLine();

                    Inquilino inq = new Inquilino(nome, cognome, appartamento, telefono);

                    System.out.print("Quanti contatori? ");
                    int n = input.nextInt();
                    input.nextLine();

                    for (int i = 0; i < n; i++) {
                        System.out.println("  Contatore " + (i + 1) + ":");
                        System.out.print("  Tipo (Acqua/Gas/Luce): ");
                        String tipo = input.nextLine();
                        System.out.print("  Lettura attuale: ");
                        double attuale = input.nextDouble();
                        System.out.print("  Lettura precedente: ");
                        double precedente = input.nextDouble();
                        input.nextLine();
                        System.out.print("  Unita di misura: ");
                        String unita = input.nextLine();
                        System.out.print("  Prezzo unitario: ");
                        double prezzo = input.nextDouble();
                        input.nextLine();

                        Contatore cont = new Contatore(tipo, attuale, precedente, unita, prezzo);
                        inq.aggiungiContatore(cont);
                    }

                    gestione.AggiungiInquilino(inq);
                    gestione.salvaFile();
                    System.out.println("Inquilino aggiunto e salvato!");
                    break;

                case 2:
                    System.out.print("\nCognome da cercare: ");
                    String cerca = input.nextLine();
                    Inquilino trovato = gestione.CercaPerCognome(cerca);
                    if (trovato != null) {
                        System.out.println(trovato);
                    } else {
                        System.out.println("Inquilino non trovato.");
                    }
                    break;

                case 3:
                    System.out.println("\n Lista Inquilini");
                    if (gestione.getLista().isEmpty()) {
                        System.out.println("Nessun inquilino presente.");
                    } else {
                        for (int i = 0; i < gestione.getLista().size(); i++) {
                            System.out.println("[" + (i + 1) + "] " + gestione.getLista().get(i));
                        }
                    }
                    break;

                case 4:
                    if (gestione.getLista().isEmpty()) {
                        System.out.println("Nessun inquilino presente.");
                    } else {
                        System.out.println("\nScegli il numero da cancellare:");
                        for (int i = 0; i < gestione.getLista().size(); i++) {
                            System.out.println("  " + (i + 1) + ". "
                                    + gestione.getLista().get(i).getNome() + " "
                                    + gestione.getLista().get(i).getCognome());
                        }
                        System.out.print("Numero: ");
                        int num = input.nextInt();
                        input.nextLine();
                        gestione.CancellaInquilino(num - 1);
                        gestione.salvaFile();
                        System.out.println("Inquilino cancellato.");
                    }
                    break;

                case 5:
                    System.out.println("\nCosto annuale intero condominio: "
                            + gestione.getCostoAnnualeCondominio() + " euro");
                    break;

                case 6:
                    System.out.println("Uscita dal programma");
                    c = false;
                    break;

                default:
                    System.out.println("Scelta non valida!");
            }
        }

        input.close();
    }
}