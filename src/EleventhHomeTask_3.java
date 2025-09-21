import java.util.Scanner;

public class EleventhHomeTask_3 {
    public static void main(String[] args) {
        System.out.println("Введите строку 1: ");
        Scanner scanner_first = new Scanner(System.in);
        String string_first = scanner_first.next();

        System.out.println("Введите строку 2: ");
        Scanner scanner_second = new Scanner(System.in);
        String string_second = scanner_second.next();

        System.out.println("Введите строку 3: ");
        Scanner scanner_third = new Scanner(System.in);
        String string_third = scanner_third.next();

        if (string_first.length() < string_second.length()) {
            System.out.println(string_first + "," + " " + "длина строки: " + string_second.length());
        }

        if (string_third.length() < string_second.length()) {
            System.out.println(string_third + "," + " " + "длина строки: " + string_third.length());
        }

        System.out.println();
    }
}