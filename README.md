# Bibliotekssystem (Java OOP – Gruppexamination)

Ett konsolbaserat hanteringssystem för ett bibliotek byggt i Java. Programmet demonstrerar objektorienterad programmering med arv, abstrakta metoder, inkapsling, polymorfism samt felhantering och rollbaserad meny för gäster och personal.

## Funktioner
* **Gästläge:**
  * Visa samtliga medier i bibliotekets samling (`Bok`, `Tidning` och `Spel`).
  * Söka exakt på `ID` eller göra fritextsökning på delar av ord (utan hänsyn till stora/små bokstäver) i titel, författare, utgivare, förlag, utgivningsdatum och plattform.
* **Personalläge (kräver lösenord):**
  * **Lägga till** nya böcker, tidningar och spel med unikt ID.
  * **Ändra** befintliga medier (med validering som stoppar ogiltiga värden, t.ex. tom text, ogiltigt utgivningsår eller felaktig åldersgräns).
  * **Ta bort** medier via ID.
* **Kraschsäker inmatning:** All sifferinmatning valideras med `try/catch` så att felaktig inmatning ger ett tydligt meddelande och låter användaren försöka igen.

## Projektstruktur (`src/`)
* **`Media.java`** – Abstrakt superklass med gemensamma fält (`titel`, `id`), validering av titel samt den abstrakta metoden `visaInfo()`.
* **`Bok.java`** – Subklass till `Media` med fält och validering för `forfattare`, `utgivare` och `utgivningsar` (1–2026).
* **`Tidning.java`** – Subklass till `Media` med fält och validering för `utgivningsdatum` och `forlag`.
* **`Spel.java`** – Subklass till `Media` med fält och validering för `plattform` och `aldersgrans` (3–18+).
* **`Main.java`** – Hanterar bibliotekets `List<Media>`, förladdar startobjekt och startar programmet.
* **`MenyHanterare.java`** – Styr huvudmenyn i en `while`-loop, hanterar gäst-/personalroller, CRUD-funktioner för personal samt kraschsäker sifferinmatning (`lasHelTal`).
* **`SokHanterare.java`** – Hanterar exakt ID-sökning samt fritextsökning över flera fält.

## Installation och körning
1. **Klona repot:**
   ```bash
   git clone https://github.com/AdamSkauby/javaExamination2.git
   ```
2. **Öppna i IntelliJ IDEA:**
   * Välj **File -> Open...** och markera projektmappen `javaExamination2`.
   * Kontrollera att mappen `src` är markerad som **Sources Root** (blå mappikon). Om inte: högerklicka på `src` -> **Mark Directory as** -> **Sources Root**.
3. **Kör programmet:**
   * Öppna `src/Main.java` och klicka på den gröna kör-pilen bredvid `public static void main(String[] args)`.
   * För att testa personalläget i menyn, välj **3. Logga in som personal** och ange lösenordet **`Bok1234`**.
