package src;

public class IO {
    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String CYAN = "\u001B[36m";

    public static void println(Object o) {
        System.out.println(o);
    }

    public static void println(String s) {
        System.out.println(s);
    }

    public static void print(String s) {
        System.out.print(s);
    }

    public static void header(String title) {
        println(GREEN + "=================================" + RESET);
        println(CYAN + "  " + title + RESET);
        println(GREEN + "=================================" + RESET);
    }

    public static void section(String title) {
        println("\n" + CYAN + "> " + title + RESET);
    }

    public static void separator() {
        println("---------------------------------");
    }
}
