import java.util.Scanner;

public class EleventhHomeTask_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите слово");
        String word = scanner.nextLine();

        StringBuilder result = new StringBuilder();
        int i;
        for (i = 0; i < word.length(); i++) {

            char x = word.charAt(i);
            result.append(x).append(x);


        }
        System.out.println("Результат:" + result.toString());

        scanner.close();
    }
}
