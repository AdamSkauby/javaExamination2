import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final String BIBLIOTEKARIE_LOSENORD = "Bok1234";
    private final List<Media> samling = new ArrayList<>();

    private static void fragaOmBibliotekarie(Scanner scanner) {
        System.out.print("Är du bibliotekarie? (ja/nej): ");
        String svar = scanner.nextLine().trim();

        if (svar.equalsIgnoreCase("ja")) {
            System.out.print("Ange lösenord: ");
            String losenord = scanner.nextLine();

            if (BIBLIOTEKARIE_LOSENORD.equals(losenord)) {
                System.out.println("Inloggad som bibliotekarie.");
            } else {
                System.out.println("Fel lösenord.");
            }
        }
    }

    public void laggTill(Media media) {
        if (media != null) {
            samling.add(media);
        }
    }

    public List<Media> hamtaAlla() {
        return Collections.unmodifiableList(samling);
    }

    public void visaAlla() {
        for (Media media : samling) {
            media.visaInfo();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		Main bibliotek = new Main();

        bibliotek.laggTill(new Tidning("Aftonbladet", 1, "2026-12-09", "Schibsted"));
        bibliotek.laggTill(new Tidning("Dagens Nyheter", 2, "2026-12-09", "Bonnier"));
        bibliotek.laggTill(new Tidning("Kalle Anka & Co", 3, "2026-12-07", "Egmont"));
		bibliotek.laggTill(new Bok("Pippi Långstrump", 4, "Astrid Lindgren", "Rabén & Sjögren", 1945));
		bibliotek.laggTill(new Bok("Män som hatar kvinnor", 5, "Stieg Larsson", "Norstedts", 2005));
        bibliotek.laggTill(new Spel("Halo 2", 6, "Xbox", 16));
        bibliotek.laggTill(new Spel("Mario Kart World", 7, "Nintendo", 3));

		MenyHanterare meny = new MenyHanterare();
		meny.startaMeny(bibliotek, scanner);

		scanner.close();
    }
}
