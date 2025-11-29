import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;

public class Menu {
    private static List<Veicolo> veicoli = new ArrayList<>();
    private static List<Cliente> clienti = new ArrayList<>();
    private static List<Noleggio> noleggi = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("***** AUTONOLEGGIO *****");
            System.out.println("Cosa vuoi fare?");
            System.out.println("1 - Registra Autovettura");
            System.out.println("2 - Registra Furgone");
            System.out.println("3 - Registra Cliente");
            System.out.println("4 - Registra Noleggio");
            System.out.println("5 - Lista Veicoli");
            System.out.println("6 - Lista Clienti");
            System.out.println("7 - Lista Noleggi");
            System.out.println("8 - Esci");


            int scelta = scanner.nextInt();
            scanner.nextLine();

            switch (scelta) {
                case 1:
                    inserisciAutovettura(scanner);
                    break;
                case 2:
                    inserisciFurgone(scanner);
                    break;
                case 3:
                    inserisciCliente(scanner);
                    break;
                case 4:
                    inserisciNoleggio(scanner);
                    break;
                case 5:
                    veicoli.forEach(System.out::println);
                    break;
                case 6:
                    clienti.forEach(System.out::println);
                    break;
                case 7:
                    noleggi.forEach(System.out::println);
                    break;
                case 8:
                    System.exit(0);
            }
        }
    }

    private static void inserisciAutovettura(Scanner sc) {
        System.out.print("Marca: ");
        String marca = sc.nextLine();
        System.out.print("Modello: ");
        String modello = sc.nextLine();
        System.out.print("Targa: ");
        String targa = sc.nextLine();
        System.out.print("Tariffa giornaliera: ");
        double tariffa = sc.nextDouble();
        System.out.print("Numero porte: ");
        byte porte = (byte) sc.nextInt();
        System.out.print("Numero posti: ");
        byte posti = (byte) sc.nextInt();
        sc.nextLine();
        veicoli.add(new Autovettura(marca, modello, targa, tariffa, porte, posti));
    }


    private static void inserisciFurgone(Scanner sc) {
        System.out.print("Marca: ");
        String marca = sc.nextLine();
        System.out.print("Modello: ");
        String modello = sc.nextLine();
        System.out.print("Targa: ");
        String targa = sc.nextLine();
        System.out.print("Tariffa giornaliera: ");
        double tariffa = sc.nextDouble();
        System.out.print("Portata (kg): ");
        double portata = sc.nextDouble();
        System.out.print("Lunghezza (cm): ");
        double lunghezza = sc.nextDouble();
        System.out.print("Larghezza (cm): ");
        double larghezza = sc.nextDouble();
        System.out.print("Altezza (cm): ");
        double altezza = sc.nextDouble();
        sc.nextLine();
        veicoli.add(new Furgone(marca, modello, targa, tariffa, portata, lunghezza, larghezza, altezza));
    }

    private static void inserisciCliente(Scanner sc) {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Cognome: ");
        String cognome = sc.nextLine();
        System.out.print("Numero patente: ");
        String patente = sc.nextLine();
        clienti.add(new Cliente(nome, cognome, patente));
    }

    private static void inserisciNoleggio(Scanner sc) {
        if (veicoli.isEmpty() || clienti.isEmpty()) {
            System.out.println("Devi prima inserire almeno un veicolo e un cliente!");
            return;
        }

        System.out.println("Scegli veicolo:");
        for (int i = 0; i < veicoli.size(); i++) {
            System.out.println(i + " - " + veicoli.get(i));
        }
        int idxVeicolo = sc.nextInt();
        sc.nextLine();

        System.out.println("Scegli cliente:");
        for (int i = 0; i < clienti.size(); i++) {
            System.out.println(i + " - " + clienti.get(i));
        }
        int idxCliente = sc.nextInt();
        sc.nextLine();

        System.out.print("Data inizio (YYYY-MM-DD): ");
        LocalDate inizio = LocalDate.parse(sc.nextLine());
        System.out.print("Data fine (YYYY-MM-DD): ");
        LocalDate fine = LocalDate.parse(sc.nextLine());

        noleggi.add(new Noleggio(inizio, fine, veicoli.get(idxVeicolo), clienti.get(idxCliente)));
    }

}
