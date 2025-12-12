package p2;

public class P2_Main {
    public static String shortenToLowerCase(String input, int shortenBy) {
        if (shortenBy >= input.length()) {
            return "";
        }
        String shortend = input.substring(0, (input.length() - shortenBy));
        shortend = shortend.toLowerCase();

        return shortend;
    }
    public static void main(String[] args) {
        System.out.println("Hello from P2_Main");
        System.out.println( shortenToLowerCase("RindfLeischetikETTierung", 13));
    }
}
