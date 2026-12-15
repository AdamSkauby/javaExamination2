import java.util.Scanner;

public class MenyHanterare {
    private static final String BIBLIOTEKARIE_LOSENORD = "Bok1234";
    private static final int TYP_BOK = 1;
    private static final int TYP_TIDNING = 2;
    private static final int TYP_SPEL = 3;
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
                    SokHanterare sokHanterare = new SokHanterare();
                    sokHanterare.sokMedia(bibliotek, scanner);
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
        System.out.println("Välj typ: " + TYP_BOK + ". Bok  "
                + TYP_TIDNING + ". Tidning  " + TYP_SPEL + ". Spel");
        int typ = lasHelTal(scanner, "Typ: ");
        if (typ != TYP_BOK && typ != TYP_TIDNING && typ != TYP_SPEL) {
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

        befintligtMedia.setTitel(lasTextEllerBefintlig(
                scanner, "Titel", befintligtMedia.getTitel()));

        if (befintligtMedia instanceof Bok) {
            Bok bok = (Bok) befintligtMedia;
            bok.setForfattare(lasTextEllerBefintlig(scanner, "Författare", bok.getForfattare()));
            bok.setUtgivare(lasTextEllerBefintlig(scanner, "Utgivare", bok.getUtgivare()));
            bok.setUtgivningsar(lasHelTalEllerBefintligt(
                    scanner, "Utgivningsår", bok.getUtgivningsar()));
        } else if (befintligtMedia instanceof Tidning) {
            Tidning tidning = (Tidning) befintligtMedia;
            tidning.setUtgivningsdatum(lasTextEllerBefintlig(
                    scanner, "Utgivningsdatum", tidning.getUtgivningsdatum()));
            tidning.setForlag(lasTextEllerBefintlig(scanner, "Förlag", tidning.getForlag()));
        } else if (befintligtMedia instanceof Spel) {
            Spel spel = (Spel) befintligtMedia;
            spel.setPlattform(lasTextEllerBefintlig(scanner, "Plattform", spel.getPlattform()));
            spel.setAldersgrans(lasHelTalEllerBefintligt(
                    scanner, "Åldersgräns", spel.getAldersgrans()));
        }
        System.out.println("Mediet har ändrats.");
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
            case TYP_BOK:
                String forfattare = lasText(scanner, "Författare: ");
                String utgivare = lasText(scanner, "Utgivare: ");
                int utgivningsar = lasHelTal(scanner, "Utgivningsår: ");
                return new Bok(titel, id, forfattare, utgivare, utgivningsar);
            case TYP_TIDNING:
                String utgivningsdatum = lasText(scanner, "Utgivningsdatum: ");
                String forlag = lasText(scanner, "Förlag: ");
                return new Tidning(titel, id, utgivningsdatum, forlag);
            case TYP_SPEL:
                String plattform = lasText(scanner, "Plattform: ");
                int aldersgrans = lasHelTal(scanner, "Åldersgräns: ");
                return new Spel(titel, id, plattform, aldersgrans);
            default:
                throw new IllegalArgumentException("Ogiltig mediatyp: " + typ);
        }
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

    private static String lasTextEllerBefintlig(Scanner scanner, String falt, String befintligtVarde) {
        System.out.print(falt + " [" + befintligtVarde + "] (lämna tomt för att behålla): ");
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? befintligtVarde : input;
    }

    private static int lasHelTalEllerBefintligt(Scanner scanner, String falt, int befintligtVarde) {
        while (true) {
            System.out.print(falt + " [" + befintligtVarde + "] (lämna tomt för att behålla): ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                return befintligtVarde;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Felaktig inmatning ('" + input + "'). Skriv ett heltal och försök igen.");
            }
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
