
public class CountWords {

    public static int countWords(String str) {
        if (str == null || str.trim().isEmpty()) {
            return 0;
        }

        return str.trim().split("\\s+").length;
    }

    public static void main(String[] args) {
        System.out.println(countWords("Java is easy"));
        System.out.println(countWords("Learn Java Programming"));
        System.out.println(countWords("Hello"));
        System.out.println(countWords("   "));
    }
}
