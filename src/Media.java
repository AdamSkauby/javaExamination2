public abstract class Media {
    private static final String BIBLIOTEKETS_NAMN = "Vårt Bibliotek"; // Konstant namn som visas i välkomsttexten.
    private String titel;
    private int id;

    public Media(String titel, int id) {
        this.titel = "Okänd titel";
		setTitel(titel);
        this.id = id;
    }

	public abstract void visaInfo();

    public String getTitel() {
        return titel;
    }

    public int getId() {
        return id;
    }

	public void setTitel(String nyTitel) {
		if (nyTitel == null || nyTitel.trim().isEmpty()) {
			System.out.println("Titeln får inte vara tom. Behåller: " + this.titel);
		} else {
			this.titel = nyTitel;
		}
	}
}



