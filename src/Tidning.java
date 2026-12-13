public class Tidning extends Media {
    private String utgivningsdatum;
    private String forlag;

    public Tidning(String titel, int id, String utgivningsdatum, String forlag) {
        super(titel, id);
        this.utgivningsdatum = utgivningsdatum;
        this.forlag = forlag;
    }

    public String getUtgivningsdatum() {
        return utgivningsdatum;
    }

    public void setUtgivningsdatum(String nyttUtgivningsdatum) {
        if (nyttUtgivningsdatum == null || nyttUtgivningsdatum.trim().isEmpty()) {
            System.out.println("Utgivningsdatum får inte vara tomt. Behåller: " + utgivningsdatum);
        } else {
            utgivningsdatum = nyttUtgivningsdatum;
        }
    }

    public String getForlag() {
        return forlag;
    }

    public void setForlag(String nyttForlag) {
        if (nyttForlag == null || nyttForlag.trim().isEmpty()) {
            System.out.println("Förlag får inte vara tomt. Behåller: " + forlag);
        } else {
            forlag = nyttForlag;
        }
    }

    @Override
    public void visaInfo() {
        System.out.println("[Tidning] ID: " + getId() + " | Titel: " + getTitel()
                + " | Utgivningsdatum: " + utgivningsdatum
                + " | Förlag: " + forlag);
    }
}