import java.util.Scanner;

public class EleventhHomeTask_1 {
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

        String shortest = string_first;
        String longest = string_first;

        if (string_second.length() < shortest.length()) {
            shortest = string_second;
        }

        if (string_second.length() > longest.length()) {
            longest = string_second;
        }

        if (string_third.length() < shortest.length()) {
            shortest = string_third;
        }

        if (string_third.length() > longest.length()) {
            longest = string_third;
        }

        System.out.println("Самая короткая строка: " + shortest + ", " + "ее длина равна: " + shortest.length());
        System.out.println("Самая длинная строка: " + longest + ", " + "ее длина равна:" + longest.length());



    }
}
