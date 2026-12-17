import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ReflectionStringDemo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String literalString = "Початковий літерал";
        System.out.println("=== Спосіб 1: Строковий літерал ===");
        System.out.println("До зміни:   " + literalString);
        
        modifyStringViaReflection(literalString, "Змінений літерал!");
        System.out.println("Після зміни: " + literalString);
        
        System.out.println("Перевірка String Pool (той самий літерал): " + "Початковий літерал");


        System.out.println("\n=== Спосіб 2: Введення з клавіатури ===");
        System.out.print("Введіть початковий рядок: ");
        String inputString = scanner.nextLine();

        System.out.print("Введіть нове значення для заміни: ");
        String replacementString = scanner.nextLine();

        System.out.println("До зміни:   " + inputString);
        modifyStringViaReflection(inputString, replacementString);
        System.out.println("Після зміни: " + inputString);
        
        scanner.close();
    }

    private static void modifyStringViaReflection(String target, String newValue) {
        try {
            Field valueField = String.class.getDeclaredField("value");
            valueField.setAccessible(true);

            Object internalArray = valueField.get(target);

            if (internalArray instanceof char[]) {
                valueField.set(target, newValue.toCharArray());
            } else if (internalArray instanceof byte[]) {
                Field coderField = String.class.getDeclaredField("coder");
                coderField.setAccessible(true);

                byte[] newBytes = (byte[]) valueField.get(newValue);
                byte newCoder = coderField.getByte(newValue);

                valueField.set(target, newBytes);
                coderField.setByte(target, newCoder);
            }
        } catch (NoSuchFieldException | IllegalAccessException e) {
            System.err.println("Помилка рефлексії (перевірте --add-opens): " + e.getMessage());
        }
    }
}
