public class Furgone extends Veicolo{
    private double portataInKg;
    private double lunghezza;
    private double larghezza;
    private double altezzaInCm;

    public Furgone( String marca, String modello, String numeroDiTarga,
                        double tariffaGiornalieraInEuro, double portataInKg, double lunghezza,
                        double larghezza, double altezzaInCm) {
        super(marca, modello, numeroDiTarga, tariffaGiornalieraInEuro);
        this.portataInKg = portataInKg;
        this.lunghezza = lunghezza;
        this.larghezza = larghezza;
        this.altezzaInCm = altezzaInCm;
    }

    public double getPortataInKg() {
        return portataInKg;
    }

    public double getLunghezza() {
        return lunghezza;
    }

    public double getLarghezza() {
        return larghezza;
    }

    public double getAltezzaInCm() {
        return altezzaInCm;
    }

    public void setPortataInKg(double portataInKg) {
        this.portataInKg = portataInKg;
    }

    public void setLunghezza(double lunghezza) {
        this.lunghezza = lunghezza;
    }

    public void setLarghezza(double larghezza) {
        this.larghezza = larghezza;
    }

    public void setAltezzaInCm(double altezzaInCm) {
        this.altezzaInCm = altezzaInCm;
    }

    @Override
    public String toString() {
        return super.toString() + "\n" +
                "Portata In Kg = " + portataInKg + "\n" +
                "Lunghezza = " + lunghezza + "\n" +
                "Larghezza = " + larghezza + "\n" +
                "Altezza In Cm = " + altezzaInCm + "\n"
                ;
    }
}
