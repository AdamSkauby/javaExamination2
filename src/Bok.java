public class Bok extends Media {
	private static final int MAX_AR = 2026;

	private String forfattare;
	private String utgivare;
	private int utgivningsar;

	public Bok(String titel, int id, String forfattare, String utgivare, int utgivningsar) {
		super(titel, id);
		this.forfattare = "Okänd författare";
		setForfattare(forfattare);
		this.utgivare = "Okänd utgivare";
		setUtgivare(utgivare);
		this.utgivningsar = 2000;
		setUtgivningsar(utgivningsar);
	}

	@Override
	public void visaInfo() {
		System.out.println("[Bok] ID: " + getId() + " | Titel: " + getTitel()
			+ " | Författare: " + forfattare + " | Utgivare: " + utgivare
			+ " | Utgivningsår: " + utgivningsar);
	}

	public String getForfattare() {
		return forfattare;
	}

	public String getUtgivare() {
		return utgivare;
	}

	public int getUtgivningsar() {
		return utgivningsar;
	}

	public void setForfattare(String nyForfattare) {
		if (nyForfattare == null || nyForfattare.trim().isEmpty()) {
			System.out.println("Författare får inte vara tom. Behåller: " + this.forfattare);
		} else {
			this.forfattare = nyForfattare;
		}
	}

	public void setUtgivare(String nyUtgivare) {
		if (nyUtgivare == null || nyUtgivare.trim().isEmpty()) {
			System.out.println("Utgivare får inte vara tom. Behåller: " + this.utgivare);
		} else {
			this.utgivare = nyUtgivare;
		}
	}

	public void setUtgivningsar(int nyttAr) {
		if (nyttAr <= 0 || nyttAr > MAX_AR) {
			System.out.println("Ogiltigt utgivningsår (" + nyttAr + "). Måste vara 1–" + MAX_AR + ". Behåller: " + this.utgivningsar);
		} else {
			this.utgivningsar = nyttAr;
		}
	}
}
