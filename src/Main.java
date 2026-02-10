/**
 * Program: Byggföretagssystem
 * Beskrivning: Programmet låter användaren skapa och hantera beställningar av byggnader
 * (Villa, Radhus, Garage, Lägenhetshus) via en textbaserad meny i konsolen.
 *
 * Författare: Haroon Irfan
 * Version: 6.7
 * Since: TODAY
 */
public class Main {
    /**
     * Startar programmet genom att skapa ett Byggforetag och visa menyn.
     * @param args kommandorads
     * argument (används inte)
     */     
    public static void main(String[] args) {
        Byggforetag byggforetag = new Byggforetag();
        byggforetag.visaMeny();
    }
}
