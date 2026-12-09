public abstract class Media {
    private static final String BIBLIOTEKETS_NAMN = "Vårt Bibliotek"; // Konstant namn som visas i välkomsttexten.
    private String titel;
    private int id;

    public Media(String titel, int id) {
        this.titel = titel;
        this.id = id;
    }

    public String getTitel() {
        return titel;
    }

    public int getId() {
        return id;
    }
}

