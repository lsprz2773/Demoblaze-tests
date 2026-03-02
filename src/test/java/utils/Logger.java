package utils;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Logger {

    private static final String RESET  = "\u001B[0m";
    private static final String GREEN  = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String CYAN   = "\u001B[36m";

    private static String time() {
        return LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }

    public static void action(String msg) {
        System.out.println(CYAN + "[" + time() + "] [ACTION]  " + msg + RESET);
    }

    public static void verify(String msg) {
        System.out.println(GREEN + "[" + time() + "] [VERIFY]  \u2713 " + msg + RESET);
    }

    public static void info(String msg) {
        System.out.println(YELLOW + "[" + time() + "] [INFO]    " + msg + RESET);
    }

    public static void testStart(String testId, String description) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println(YELLOW + "[" + time() + "] [TEST]    \u25B6 " + testId + ": " + description + RESET);
        System.out.println("=".repeat(60));
    }

    public static void testPass(String testId) {
        System.out.println(GREEN + "[" + time() + "] [RESULT]  \u2705 " + testId + " PASSED" + RESET);
        System.out.println("=".repeat(60) + "\n");
    }
}