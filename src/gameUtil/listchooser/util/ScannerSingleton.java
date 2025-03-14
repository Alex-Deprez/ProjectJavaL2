package gameUtil.listchooser.util;

import java.util.Scanner;

public class ScannerSingleton {
    private static final Scanner scanner = new Scanner(System.in);

    private ScannerSingleton() {}

    public static Scanner getInstance() {
        return scanner;
    }

    public static void close() {
        scanner.close();
    }
}
