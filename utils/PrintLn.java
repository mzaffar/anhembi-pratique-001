package utils;

public class PrintLn {
    // Cores
    public static final String RESET = "\u001B[0m";
    public static final String BLACK = "\u001B[30m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";

    // Estilos
    public static final String BOLD = "\u001B[1m";
    public static final String ITALIC = "\u001B[3m";
    public static final String UNDERLINE = "\u001B[4m";

    // Métodos utilitários
    public static void printRed(String text) {
        System.out.println(RED + text + RESET);
    }

    public static void printGreen(String text) {
        System.out.println(GREEN + text + RESET);
    }

    public static void printYellow(String text) {
        System.out.println(YELLOW + text + RESET);
    }

    public static void printBlue(String text) {
        System.out.println(BLUE + text + RESET);
    }

    public static void printError(String text) {
        System.out.println(RED + "Erro: " + text + RESET);
    }

    public static void printSuccess(String text) {
        System.out.println(GREEN + "✓ " + text + RESET);
    }

    public static void printHeader(String text) {
        System.out.println(BOLD + CYAN + "--- " + text + " ---" + RESET);
    }
}
