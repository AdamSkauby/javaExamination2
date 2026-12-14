import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    private final List<Media> samling = new ArrayList<>();

    public boolean laggTill(Media media) {
        if (media == null || hittaMedia(media.getId()) != null) {
            return false;
        }
        samling.add(media);
        return true;
    }

    public boolean uppdatera(Media media) {
        if (media == null) {
            return false;
        }
        for (int i = 0; i < samling.size(); i++) {
            if (samling.get(i).getId() == media.getId()) {
                samling.set(i, media);
                return true;
            }
        }
        return false;
    }

    public boolean taBort(int id) {
        Media media = hittaMedia(id);
        return media != null && samling.remove(media);
    }

    public Media hittaMedia(int id) {
        for (Media media : samling) {
            if (media.getId() == id) {
                return media;
            }
        }
        return null;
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
