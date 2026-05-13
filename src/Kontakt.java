public class Kontakt {
    private String jmeno;
    private String telefon;
    private String email;

    public Kontakt(String jmeno, String telefon, String email) {
        this.jmeno = jmeno;
        this.telefon = telefon;
        this.email = email;
    }

    public String getJmeno() {
        return jmeno;
    }

    public String getTelefon() {
        return telefon;
    }

    public String getEmail() {
        return email;
    }

    public void setJmeno(String jmeno) {
        this.jmeno = jmeno;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %s", jmeno, telefon, email);
    }
}
