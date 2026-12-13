public class Spel extends Media {
    private final static int MIN_ALDER = 3;
    private final static int MAX_ALDER = 18;

    private String plattform;
    private int aldersgrans;

    public Spel(String titel, int id, String plattform, int aldersgrans) {
        super(titel, id);
        this.plattform = "Okänd plattform";
        setPlattform(plattform);
        this.aldersgrans = MIN_ALDER;
        setAldersgrans(aldersgrans);
    }

    @Override
    public void visaInfo() {
        System.out.println("[Spel] ID: " + getId()
                + " | Titel: " + getTitel()
                + " | Plattform: " + plattform
                + " | Åldersgräns: " + aldersgrans + "+");
    }

    public String getPlattform() {
        return plattform;
    }

    public int getAldersgrans() {
        return aldersgrans;
    }

    public void setPlattform(String nyPlattform) {
        if (nyPlattform == null || nyPlattform.trim().isEmpty()) {
            System.out.println("Plattform får inte vara tom. Behåller: " + this.plattform);
        } else {
            this.plattform = nyPlattform;
        }
    }

    public void setAldersgrans(int nyAldersgrans) {
        if (nyAldersgrans < MIN_ALDER) {
            System.out.println("Ogiltigt åldersgräns (" + nyAldersgrans + "). Åldersgränsen måste vara " + MIN_ALDER + "+" + ". Behåller: " + this.aldersgrans);
        } else if (nyAldersgrans > MAX_ALDER) {
            System.out.println("Sätter åldersgränsen (" + nyAldersgrans + ") till " + MAX_ALDER + "+");
            this.aldersgrans = MAX_ALDER;
        } else {
            this.aldersgrans = nyAldersgrans;
        }
    }
}
