import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Noleggio {
    private LocalDate dataInizio;
    private LocalDate dataFine;
    private Veicolo veicolo;
    private Cliente cliente;
    private double TotaleEuro;
    public Noleggio(LocalDate dataInizio, LocalDate dataFine, Veicolo veicolo, Cliente cliente) {
        this.dataInizio = dataInizio;
        this.dataFine = dataFine;
        this.veicolo = veicolo;
        this.cliente = cliente;
        this.TotaleEuro = calcolaImportoTotale();
    }

    public double calcolaImportoTotale() {
            long giorni = ChronoUnit.DAYS.between(dataInizio, dataFine) +1;
            return giorni * getVeicolo().getTariffaGiornalieraInEuro();
    }

    public LocalDate getDataInizio() {
        return dataInizio;
    }

    public LocalDate getDataFine() {
        return dataFine;
    }

    public Veicolo getVeicolo() {
        return veicolo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setDataInizio(LocalDate dataInizio) {
        this.dataInizio = dataInizio;
    }

    public void setDataFine(LocalDate dataFine) {
        this.dataFine = dataFine;
    }

    public void setVeicolo(Veicolo veicolo) {
        this.veicolo = veicolo;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "NOLEGGIO: " + "\n" +
                "Data Inizio = " + dataInizio + "\n" +
                "Data Fine = " + dataFine + "\n" +
                " " + "\n" +
                 veicolo + "\n" +
                 cliente + "\n" +
                "Totale = " + TotaleEuro + " €" + "\n"
                ;
    }
}
