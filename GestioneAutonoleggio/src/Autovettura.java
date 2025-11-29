public class Autovettura extends Veicolo{
    private  byte numeroDiPorte;
    private  byte numeroDiPosti;

    public Autovettura( String marca, String modello, String numeroDiTarga,
                        double tariffaGiornalieraInEuro, byte numeroDiPorte, byte numeroDiPosti) {
        super(marca, modello, numeroDiTarga, tariffaGiornalieraInEuro);
        this.numeroDiPorte = numeroDiPorte;
        this.numeroDiPosti = numeroDiPosti;
    }

    public byte getNumeroDiPorte() {
        return numeroDiPorte;
    }

    public byte getNumeroDiPosti() {
        return numeroDiPosti;
    }

    public void setNumeroDiPorte(byte numeroDiPorte) {
        this.numeroDiPorte = numeroDiPorte;
    }

    public void setNumeroDiPosti(byte numeroDiPosti) {
        this.numeroDiPosti = numeroDiPosti;
    }

    @Override
    public String toString() {
        return super.toString() + "\n" +
                "Numero Di Porte = " + numeroDiPorte + "\n" +
                "Numero Di Posti = " + numeroDiPosti + "\n"
                ;
    }
}
