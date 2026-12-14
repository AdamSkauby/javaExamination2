import java.util.Scanner;

public class MenyHanterare {
    private static final String BIBLIOTEKARIE_LOSENORD = "Bok1234";
    private boolean arPersonal;

    public void startaMeny(Main bibliotek, Scanner scanner) {
        boolean igang = true;

        while (igang) {
            System.out.println("\n========================================");
            System.out.println("   VÄLKOMMEN TILL BIBLIOTEKET (" + (arPersonal ? "PERSONAL" : "GÄST") + ")");
            System.out.println("========================================");
            System.out.println("1. Visa alla medier");
            System.out.println("2. Sök efter media");
            if (arPersonal) {
                System.out.println("3. Lägg till media");
                System.out.println("4. Ändra media");
                System.out.println("5. Ta bort media");
                System.out.println("6. Logga ut från personal");
            } else {
                System.out.println("3. Logga in som personal");
            }
            System.out.println("0. Avsluta");

            int val = lasHelTal(scanner, "Välj ett alternativ: ");
            switch (val) {
                case 1:
                    bibliotek.visaAlla();
                    break;
                case 2:
                    System.out.println("Sökfunktion kopplas in här...");
                    break;
                case 3:
                    if (arPersonal) {
                        laggTillMedia(bibliotek, scanner);
                    } else {
                        loggaInPersonal(scanner);
                    }
                    break;
                case 4:
                    if (arPersonal) {
                        andraMedia(bibliotek, scanner);
                    } else {
                        visaOgiltigtVal(val);
                    }
                    break;
                case 5:
                    if (arPersonal) {
                        raderaMedia(bibliotek, scanner);
                    } else {
                        visaOgiltigtVal(val);
                    }
                    break;
                case 6:
                    if (arPersonal) {
                        arPersonal = false;
                        System.out.println("Du har loggat ut från personal-läget.");
                    } else {
                        visaOgiltigtVal(val);
                    }
                    break;
                case 0:
                    igang = false;
                    System.out.println("Avslutar programmet. Välkommen åter!");
                    break;
                default:
                    visaOgiltigtVal(val);
            }
        }
    }

    private void laggTillMedia(Main bibliotek, Scanner scanner) {
        System.out.println("Välj typ: 1. Bok  2. Tidning  3. Spel");
        int typ = lasHelTal(scanner, "Typ: ");
        if (typ < 1 || typ > 3) {
            System.out.println("Ogiltig mediatyp.");
            return;
        }

        int id = lasHelTal(scanner, "ID: ");
        if (bibliotek.hittaMedia(id) != null) {
            System.out.println("Det ID-numret används redan.");
            return;
        }

        Media media = lasMedia(scanner, typ, id);
        if (bibliotek.laggTill(media)) {
            System.out.println("Mediet har lagts till.");
        } else {
            System.out.println("Mediet kunde inte läggas till. Kontrollera att ID-numret är unikt.");
        }
    }

    private void andraMedia(Main bibliotek, Scanner scanner) {
        bibliotek.visaAlla();
        int id = lasHelTal(scanner, "Ange ID för mediet som ska ändras: ");
        Media befintligtMedia = bibliotek.hittaMedia(id);
        if (befintligtMedia == null) {
            System.out.println("Hittade inget media med det ID-numret.");
            return;
        }

        int typ = hamtaTyp(befintligtMedia);
        Media uppdateratMedia = lasMedia(scanner, typ, id);
        if (bibliotek.uppdatera(uppdateratMedia)) {
            System.out.println("Mediet har ändrats.");
        } else {
            System.out.println("Mediet kunde inte ändras.");
        }
    }

    private void raderaMedia(Main bibliotek, Scanner scanner) {
        bibliotek.visaAlla();
        int id = lasHelTal(scanner, "Ange ID för mediet som ska raderas: ");
        if (bibliotek.taBort(id)) {
            System.out.println("Mediet har raderats.");
        } else {
            System.out.println("Hittade inget media med det ID-numret.");
        }
    }

    private Media lasMedia(Scanner scanner, int typ, int id) {
        String titel = lasText(scanner, "Titel: ");
        switch (typ) {
            case 1:
                String forfattare = lasText(scanner, "Författare: ");
                String utgivare = lasText(scanner, "Utgivare: ");
                int utgivningsar = lasHelTal(scanner, "Utgivningsår: ");
                return new Bok(titel, id, forfattare, utgivare, utgivningsar);
            case 2:
                String utgivningsdatum = lasText(scanner, "Utgivningsdatum: ");
                String forlag = lasText(scanner, "Förlag: ");
                return new Tidning(titel, id, utgivningsdatum, forlag);
            case 3:
                String plattform = lasText(scanner, "Plattform: ");
                int aldersgrans = lasHelTal(scanner, "Åldersgräns: ");
                return new Spel(titel, id, plattform, aldersgrans);
            default:
                throw new IllegalArgumentException("Ogiltig mediatyp: " + typ);
        }
    }

    private int hamtaTyp(Media media) {
        if (media instanceof Bok) {
            return 1;
        }
        if (media instanceof Tidning) {
            return 2;
        }
        if (media instanceof Spel) {
            return 3;
        }
        throw new IllegalArgumentException("Okänd mediatyp: " + media.getClass().getName());
    }

    private void loggaInPersonal(Scanner scanner) {
        System.out.print("Ange lösenord: ");
        String losenord = scanner.nextLine();

        if (BIBLIOTEKARIE_LOSENORD.equals(losenord)) {
            arPersonal = true;
            System.out.println("Inloggad som personal! Du har nu tillgång till personalmenyn.");
        } else {
            System.out.println("Fel lösenord. Du är kvar i gästläge.");
        }
    }

    private static String lasText(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Värdet får inte vara tomt.");
        }
    }

    public static int lasHelTal(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Felaktig inmatning ('" + input + "'). Skriv ett heltal och försök igen.");
            }
        }
    }

    private static void visaOgiltigtVal(int val) {
        System.out.println("Ogiltigt val (" + val + "), försök igen.");
    }
}
