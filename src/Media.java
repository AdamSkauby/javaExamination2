public abstract class Media {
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

