public class Veicolo {
    private String marca;
    private String modello;
    private String numeroDiTarga;
    private double tariffaGiornalieraInEuro;

    public Veicolo(String marca, String modello, String numeroDiTarga, double tariffaGiornalieraInEuro) {
        this.marca = marca;
        this.modello = modello;
        this.numeroDiTarga = numeroDiTarga;
        this.tariffaGiornalieraInEuro = tariffaGiornalieraInEuro;
    }

    public String getMarca() {
        return marca;
    }

    public String getModello() {
        return modello;
    }

    public String getNumeroDiTarga() {
        return numeroDiTarga;
    }

    public double getTariffaGiornalieraInEuro() {
        return tariffaGiornalieraInEuro;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    public void setNumeroDiTarga(String numeroDiTarga) {
        this.numeroDiTarga = numeroDiTarga;
    }

    public void setTariffaGiornalieraInEuro(double tariffaGiornalieraInEuro) {
        this.tariffaGiornalieraInEuro = tariffaGiornalieraInEuro;
    }

    @Override
    public String toString() {
        return "VEICOLO: " + "\n" +
                "Marca = " +  marca + '\n' +
                "Modello = " + modello + '\n' +
                "Numero Di Targa = " + numeroDiTarga + '\n' +
                "Tariffa Giornaliera In Euro = " + tariffaGiornalieraInEuro + " € "
                ;
    }
}
