import java.util.Scanner;

public class Main {


    private static final String RUS_UPPER = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ";
    private static final String RUS_LOWER = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
    private static final String LAT_UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LAT_LOWER = "abcdefghijklmnopqrstuvwxyz";

    public static String transform(String text) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            result.append(mirrorChar(ch));
        }

        return result.toString();
    }

    private static char mirrorChar(char ch) {
        int index;

        index = RUS_UPPER.indexOf(ch);
        if (index != -1) {
            int mirrorIndex = RUS_UPPER.length() - 1 - index;
            return RUS_UPPER.charAt(mirrorIndex);
        }

        index = RUS_LOWER.indexOf(ch);
        if (index != -1) {
            int mirrorIndex = RUS_LOWER.length() - 1 - index;
            return RUS_LOWER.charAt(mirrorIndex);
        }

        index = LAT_UPPER.indexOf(ch);
        if (index != -1) {
            int mirrorIndex = LAT_UPPER.length() - 1 - index;
            return LAT_UPPER.charAt(mirrorIndex);
        }

        index = LAT_LOWER.indexOf(ch);
        if (index != -1) {
            int mirrorIndex = LAT_LOWER.length() - 1 - index;
            return LAT_LOWER.charAt(mirrorIndex);
        }

        return ch;
    }

    public static void printRes(String s) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Введите текст:");
        String inputText = scan.nextLine();
        String outputText = transform(inputText);
        System.out.printf("%s текст: %s",s , outputText);
        scan.close();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Выберите режим: 1 - кодировать, 2 - декодировать");

        while (true) {
            String mode = scanner.nextLine().trim();
            if ("1".equals(mode)) {
                printRes("Закодированный ");
                break;
            } else if ("2".equals(mode)) {
                printRes("Декодированный ");
                break;
            } else {
                System.out.println("Неизвестный режим: введите 1, чтобы кодировать, или 2, чтобы декодировать");
            }
        }
        scanner.close();
    }
}
