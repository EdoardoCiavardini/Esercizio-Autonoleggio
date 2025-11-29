public class Cliente {
    private String nome;
    private String cognome;
    private String numeroPatente;

    public Cliente(String nome, String cognome, String numeroPatente) {
        this.nome = nome;
        this.cognome = cognome;
        this.numeroPatente = numeroPatente;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public String getNumeroPatente() {
        return numeroPatente;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public void setNumeroPatente(String numeroPatente) {
        this.numeroPatente = numeroPatente;
    }

    @Override
    public String toString() {
        return "Cliente: " + "\n" +
                "Nome = " + nome + '\n' +
                "Cognome = " + cognome + '\n' +
                "Numero Patente = " + numeroPatente + '\n'
                ;
    }
}
