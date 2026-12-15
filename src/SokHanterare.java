import java.util.List;
import java.util.Scanner;

public class SokHanterare {

    public void sokMedia(Main bibliotek, Scanner scanner) {
        System.out.println("\n--- SÖK MEDIA ---");
        System.out.println("1. Sök exakt på ID");
        System.out.println("2. Fritextsökning (titel, författare, förlag eller plattform)");
        int sokVal = MenyHanterare.lasHelTal(scanner, "Välj sökmetod: ");

        if (sokVal == 1) {
            sokPaId(bibliotek, scanner);
        } else if (sokVal == 2) {
            fritextSok(bibliotek, scanner);
        } else {
            System.out.println("Ogiltigt sökval (" + sokVal + ").");
        }
    }

    // Krav 6 (del 1): Sök exakt på ett fält (ID)
    private void sokPaId(Main bibliotek, Scanner scanner) {
        int soktId = MenyHanterare.lasHelTal(scanner, "Ange ID att söka efter: ");
        Media traff = bibliotek.hittaMedia(soktId);

        if (traff != null) {
            System.out.println("\nTräff hittad:");
            traff.visaInfo();
        } else {
            System.out.println("Inga träffar hittades med ID " + soktId + ".");
        }
    }

    // Krav 6 (del 2): Sök fritt på delar av ord i minst två fält (titel + subklassfält)
    private void fritextSok(Main bibliotek, Scanner scanner) {
        System.out.print("Ange sökord: ");
        String sokord = scanner.nextLine().trim().toLowerCase();

        if (sokord.isEmpty()) {
            System.out.println("Sökordet får inte vara tomt.");
            return;
        }

        List<Media> allaMedier = bibliotek.hamtaAlla();
        int antalTraffar = 0;

        System.out.println("\nSökresultat för \"" + sokord + "\":");
        for (Media media : allaMedier) {
            if (matcharFritext(media, sokord)) {
                media.visaInfo();
                antalTraffar++;
            }
        }

        if (antalTraffar == 0) {
            System.out.println("Inga träffar hittades.");
        }
    }

    // Hjälpmetod som kontrollerar delar av ord (contains) utan hänsyn till stora/små bokstäver
    private boolean matcharFritext(Media media, String sokord) {
        // Fält 1: Titel (finns i alla Media)
        if (media.getTitel().toLowerCase().contains(sokord)) {
            return true;
        }

        // Fält 2+: Specifika fält beroende på subklass
        if (media instanceof Bok bok) {
            return bok.getForfattare().toLowerCase().contains(sokord)
                    || bok.getUtgivare().toLowerCase().contains(sokord);
        } else if (media instanceof Tidning tidning) {
            return tidning.getForlag().toLowerCase().contains(sokord)
                    || tidning.getUtgivningsdatum().toLowerCase().contains(sokord);
        } else if (media instanceof Spel spel) {
            return spel.getPlattform().toLowerCase().contains(sokord);
        }

        return false;
    }
}
