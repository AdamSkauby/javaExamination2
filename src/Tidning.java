public class Tidning extends Media {
    private final String utgivningsdatum;
    private final String forlag;

    public Tidning(String titel, int id, String utgivningsdatum, String forlag) {
        super(titel, id);
        this.utgivningsdatum = utgivningsdatum;
        this.forlag = forlag;
    }

    @Override
    public void visaInfo() {
        System.out.println("[Tidning] ID: " + getId() + " | Titel: " + getTitel()
                + " | Utgivningsdatum: " + utgivningsdatum
                + " | Förlag: " + forlag);
    }
}
