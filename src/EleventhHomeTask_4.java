import java.util.Scanner;

public class EleventhHomeTask_4 {
    public static void main(String[] args) {
        System.out.println("Введите 3 строки: ");
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            String text = scanner.nextLine();
            String[] words = text.split(" ");

            for (String word : words) {
                if (isAllCharsUnique(word)) {
                    System.out.println("Слово с уникальными символами: " + word);
                    scanner.close();
                    return;
                }

            }

        }
        System.out.println("Слова с уникальными символами отсутствуют");
        scanner.close();

    }

    private static boolean isAllCharsUnique(String word) {
        for (int i = 0; i < word.length(); i++) {
            char current = word.charAt(i);
            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(j) == current);
                return false;
            }
        }
        return true;
    }

}


