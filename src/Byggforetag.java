import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Klassen Byggforetag ansvarar för att hantera beställningar.
 * Den innehåller en lista med Bestallning-objekt och erbjuder funktioner för:
 * - lägga till beställning
 * - ta bort beställning
 * - lista beställningar
 * - räkna total vinst
 *
 * Klassen innehåller en Scanner-baserad meny för användarinteraktion.
 */
public class Byggforetag {

    /**
     * Lagrar alla beställningar som användaren har skapat.
     */
    private final List<Bestallning> bestallningar = new ArrayList<>();

    /**
     * Scanner används för att läsa in användarens val från konsolen.
     * Vi använder nextLine() + parsing för att undvika vanliga Scanner-problem.
     */
    private final Scanner sc = new Scanner(System.in);

    /**
     * Lägger till en beställning i listan.
     * @param b beställning som ska läggas till
     */
    public void laggTillBestallning(Bestallning b) {
        bestallningar.add(b);
    }

    /**
     * Skriver ut alla beställningar som finns lagrade.
     * Om listan är tom visas ett tydligt meddelande.
     */
    public void listaBestallningar() {
        if (bestallningar.isEmpty()) {
            System.out.println("Inga beställningar finns.");
            return;
        }

        System.out.println("\n--- Alla beställningar ---");
        for (Bestallning b : bestallningar) {
            System.out.println(
                "ID: " + b.getId() +
                " | Kund: " + b.getKundnamn() +
                " | Typ: " + b.getByggnad().getClass().getSimpleName() +
                " | Pris: " + b.getPris() + " kr"
            );
        }
    }

    /**
     * Räknar ut total vinst genom att summera priset för alla beställningar.
     * @return total vinst i kronor
     */
    public int visaVinst() {
        int total = 0;
        for (Bestallning b : bestallningar) total += b.getPris();
        return total;
    }

    /**
     * Tar bort en beställning baserat på beställnings-ID.
     * Användaren får ett tydligt meddelande om ID inte hittas.
     */
    public void taBortBestallning() {
        if (bestallningar.isEmpty()) {
            System.out.println("Inga beställningar att ta bort.");
            return;
        }

        int id = lasInt("Ange beställnings-ID att ta bort: ");
        boolean removed = bestallningar.removeIf(b -> b.getId() == id);

        System.out.println(removed
                ? "Beställning borttagen (ID: " + id + ")."
                : "Hittade ingen beställning med ID: " + id);
    }

    /**
     * Visar huvudmenyn och låter användaren välja åtgärd tills användaren avslutar.
     * Denna metod är programmets huvudsakliga "loop".
     */
    public void visaMeny() {
        while (true) {
            System.out.println("\nVälj ett alternativ:");
            System.out.println("1. Lägg till beställning");
            System.out.println("2. Ta bort beställning");
            System.out.println("3. Lista alla beställningar");
            System.out.println("4. Visa total vinst");
            System.out.println("5. Avsluta");

            int val = lasInt("Val: ");

            switch (val) {
                case 1 -> skapaBestallningViaMeny();
                case 2 -> taBortBestallning();
                case 3 -> listaBestallningar();
                case 4 -> System.out.println("Total vinst: " + visaVinst() + " kr");
                case 5 -> {
                    System.out.println("Avslutar programmet.");
                    return;
                }
                default -> System.out.println("Ogiltigt val, försök igen.");
            }
        }
    }

    /**
     * Skapar en ny beställning genom att:
     * 1) fråga användaren om byggnadstyp
     * 2) skapa rätt Byggnad-subklass (Villa/Radhus/Garage/Lagenhetshus)
     * 3) skapa Bestallning med kundnamn och id
     *
     * fångar IllegalArgumentException för att kommunicera fel på ett tydligt sätt.
     */
    private void skapaBestallningViaMeny() {
        System.out.println("\nVälj byggnadstyp:");
        System.out.println("1. Villa");
        System.out.println("2. Radhus");
        System.out.println("3. Garage");
        System.out.println("4. Lägenhetshus");

        int typ = lasInt("Val: ");

        int bestId = lasInt("Ange beställnings-ID: ");
        String kundnamn = lasString("Ange kundnamn: ");

        try {
            Byggnad byggnad = switch (typ) {
                case 1 -> skapaVilla();
                case 2 -> skapaRadhus();
                case 3 -> skapaGarage();
                case 4 -> skapaLagenhetshus();
                default -> null;
            };

            if (byggnad == null) {
                System.out.println("Ogiltig byggnadstyp.");
                return;
            }

            Bestallning b = new Bestallning(bestId, kundnamn, byggnad);
            laggTillBestallning(b);
            System.out.println("Beställning skapad: " + b);

        } catch (IllegalArgumentException ex) {
            System.out.println("Fel: " + ex.getMessage());
        }
    }

    /** Skapar en Villa baserat på användarens inmatning. @return ny Villa */
    private Villa skapaVilla() {
        int pris = lasInt("Ange pris (3 500 000 – 5 000 000): ");
        int yta = lasInt("Ange yta (150 – 230 kvm): ");
        int rum = lasInt("Ange antal rum (4 – 7): ");
        int sovrum = lasInt("Ange antal sovrum (1 – 3): ");
        int badrum = lasInt("Ange antal badrum (1 – 2): ");
        int tomtYta = lasInt("Ange tomt yta (400 – 1000 kvm): ");
        return new Villa(pris, yta, rum, sovrum, badrum, tomtYta);
    }

    /** Skapar ett Radhus baserat på användarens inmatning. @return nytt Radhus */
    private Radhus skapaRadhus() {
        int pris = lasInt("Ange pris (2 500 000 – 4 000 000): ");
        int yta = lasInt("Ange yta (150 – 230 kvm): ");
        int rum = lasInt("Ange antal rum (4 – 7): ");
        int sovrum = lasInt("Ange antal sovrum (1 – 3): ");
        int badrum = lasInt("Ange antal badrum (1 – 2): ");
        int tomtYta = lasInt("Ange tomt yta (400 – 1000 kvm): ");
        return new Radhus(pris, yta, rum, sovrum, badrum, tomtYta);
    }

    /** Skapar ett Garage baserat på användarens inmatning. @return nytt Garage */
    private Garage skapaGarage() {
        int pris = lasInt("Ange pris (500 000 – 1 000 000): ");
        int yta = lasInt("Ange yta (t.ex 20 – 80 kvm): ");
        int forradsArea = lasInt("Ange förrådsarea (5 – 20 kvm): ");
        int bilArea = lasInt("Ange bilarea (15 – 30 kvm): ");
        return new Garage(pris, yta, bilArea, forradsArea);
    }

    /** Skapar ett Lagenhetshus baserat på användarens inmatning. @return nytt Lagenhetshus */
    private Lagenhetshus skapaLagenhetshus() {
        int pris = lasInt("Ange pris (t.ex 10 000 000 – 50 000 000): ");
        int yta = lasInt("Ange yta (t.ex 500 – 3000 kvm): ");
        int antal = lasInt("Ange antal lägenheter (10 – 20): ");
        return new Lagenhetshus(pris, yta, antal);
    }

    /**
     * Läser ett heltal från användaren på ett robust sätt.
     * @param prompt text som visas innan inmatning
     * @return ett heltal
     */
    private int lasInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Skriv ett heltal.");
            }
        }
    }

    /**
     * Läser en icke-tom sträng från användaren.
     * @param prompt text som visas innan inmatning
     * @return en sträng som inte är tom
     */
    private String lasString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (!s.isBlank()) return s;
            System.out.println("Får inte vara tomt.");
        }
    }
}
