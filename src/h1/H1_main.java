package h1;

public class H1_main {
    public static void main(String[] args) {
        Bruch b1 = new Bruch(5, 3);
        Bruch b2 = new Bruch(15, 9);

        if (b1.hasSameValueAs(b2)) {
            System.out.println("b1 und b2 sind gleichwertig.");
        } else {
            System.out.println("b1 und b2 sind nicht gleichwertig.");
        }

        /*Beispiele:
            • Aus 25/5 wird nach Aufruf der Methode 5/1.
            • Aus 8/12 wird nach Aufruf der Methode 2/3.
            • Aus 4/3 wird nach Aufruf der Methode 4/3 (bleibt unverändert). */
        
        Bruch b3 = new Bruch(25, 5);
        b3.shorten();
        System.out.println("Gekuerzter Bruch b3: " + b3.zaehler + "/" + b3.nenner);
        Bruch b4 = new Bruch(8, 12);
        b4.shorten();
        System.out.println("Gekuerzter Bruch b4: " + b4.zaehler + "/" + b4.nenner);
        Bruch b5 = new Bruch(4, 3);
        b5.shorten();
        System.out.println("Gekuerzter Bruch b5: " + b5.zaehler + "/" + b5.nenner);

        /* Der größte gemeinsame Teiler von 96
        und 27 ist also 3. */

        Bruch b6 = new Bruch(96, 27);
        b6.shorten();
        System.out.println("Gekuerzter Bruch b6: " + b6.zaehler + "/" + b6.nenner);
    }
}
