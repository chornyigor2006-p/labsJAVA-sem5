import java.util.Arrays;
import java.util.List;

public class Task1_1 {
    public static String getFirstLetters(List<String> words) {
        StringBuilder sb = new StringBuilder();
        words.stream()
             .filter(word -> word != null && !word.isEmpty())
             .forEach(word -> sb.append(word.charAt(0)));
        return sb.toString();
    }

    public static void main(String[] args) {
        List<String> words = Arrays.asList("Java", "Stream", "Api", "Lambda", "Workshop");
        System.out.println("Результат: " + getFirstLetters(words)); // JSALW
    }
}
