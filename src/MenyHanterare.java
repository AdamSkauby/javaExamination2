import java.util.Scanner;

public class MenyHanterare {
	private static final String BIBLIOTEKARIE_LOSENORD = "Bok1234";
	private boolean arPersonal = false;

	public void startaMeny(Main bibliotek, Scanner scanner) {
		boolean igang = true;

		while (igang) {
			System.out.println("\n========================================");
			System.out.println("   VÄLKOMMEN TILL BIBLIOTEKET (" + (arPersonal ? "PERSONAL" : "GÄST") + ")");
			System.out.println("========================================");
			System.out.println("1. Visa alla medier");
			System.out.println("2. Sök efter media");

			if (!arPersonal) {
				System.out.println("3. Logga in som personal");
			} else {
				System.out.println("3. Lägg till media");
				System.out.println("4. Ändra media");
				System.out.println("5. Ta bort media");
				System.out.println("6. Logga ut från personal");
			}
			System.out.println("0. Avsluta");

			int val = lasHelTal(scanner, "Välj ett alternativ: ");

			if (!arPersonal) {
				switch (val) {
					case 1:
						bibliotek.visaAlla();
						break;
					case 2:
						System.out.println("Sökfunktion kopplas in här...");
						break;
					case 3:
						loggaInPersonal(scanner);
						break;
					case 0:
						igang = false;
						System.out.println("Avslutar programmet. Välkommen åter!");
						break;
					default:
						System.out.println("Ogiltigt val (" + val + "), försök igen.");
				}
			} else {
				switch (val) {
					case 1:
						bibliotek.visaAlla();
						break;
					case 2:
						System.out.println("Sökfunktion kopplas in här...");
						break;
					case 3:
						System.out.println("Lägg till media kopplas in här...");
						break;
					case 4:
						System.out.println("Ändra media kopplas in här...");
						break;
					case 5:
						System.out.println("Ta bort media kopplas in här...");
						break;
					case 6:
						arPersonal = false;
						System.out.println("Du har loggat ut från personal-läget.");
						break;
					case 0:
						igang = false;
						System.out.println("Avslutar programmet. Välkommen åter!");
						break;
					default:
						System.out.println("Ogiltigt val (" + val + "), försök igen.");
				}
			}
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
}
