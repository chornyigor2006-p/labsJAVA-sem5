import java.io.*;
import java.nio.charset.StandardCharsets;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;
import java.util.logging.*;

public class Lab10App {

    private static final Logger logger = Logger.getLogger(Lab10App.class.getName());
    
    private static Locale currentLocale = Locale.forLanguageTag("uk");
    private static ResourceBundle bundle;

    public static void main(String[] args) {
        setupLogger();
        loadLanguage(currentLocale);

        logger.info("Запуск програми (рівень INFO - піде у файл, але НЕ в консоль).");
        logger.fine("Детальне налагодження (рівень FINE - не піде нікуди через налаштування рівнів).");

        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        boolean running = true;

        while (running) {
            System.out.println(bundle.getString("menu.title"));
            System.out.println(bundle.getString("menu.encrypt"));
            System.out.println(bundle.getString("menu.decrypt"));
            System.out.println(bundle.getString("menu.language"));
            System.out.println(bundle.getString("menu.exit"));
            System.out.print(bundle.getString("menu.prompt"));

            String choice = scanner.nextLine().trim();
            logger.fine("Користувач ввів команду меню: " + choice);

            switch (choice) {
                case "1":
                    processFile(scanner, true);
                    break;
                case "2":
                    processFile(scanner, false);
                    break;
                case "3":
                    changeLanguageMenu(scanner);
                    break;
                case "0":
                    logger.info("Користувач ініціював вихід з програми.");
                    System.out.println(bundle.getString("app.exit"));
                    running = false;
                    break;
                default:
                    logger.warning("Введено неіснуючий пункт меню: " + choice);
                    System.out.println(bundle.getString("menu.invalid"));
            }
        }
        scanner.close();
    }

    private static void setupLogger() {
        try {
            logger.setUseParentHandlers(false);
            logger.setLevel(Level.INFO);

            ConsoleHandler consoleHandler = new ConsoleHandler();
            consoleHandler.setLevel(Level.WARNING);
            consoleHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(consoleHandler);

            FileHandler fileHandler = new FileHandler("app_log.txt", true);
            fileHandler.setLevel(Level.INFO);
            fileHandler.setEncoding("UTF-8");
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);

        } catch (IOException e) {
            System.err.println("Не вдалося ініціалізувати файловий логер: " + e.getMessage());
        }
    }

    private static void loadLanguage(Locale locale) {
    bundle = ResourceBundle.getBundle("resources.location.messages", locale);
    logger.info("Завантажено мовний пакет для локалі: " + locale.getLanguage());
}

    private static void changeLanguageMenu(Scanner scanner) {
        System.out.print(bundle.getString("lang.select"));
        String langChoice = scanner.nextLine().trim();

        if ("1".equals(langChoice)) {
            currentLocale = Locale.forLanguageTag("uk");
        } else if ("2".equals(langChoice)) {
            currentLocale = Locale.ENGLISH;
        } else {
            logger.warning("Невдала спроба вибору мови: " + langChoice);
            System.out.println(bundle.getString("menu.invalid"));
            return;
        }

        loadLanguage(currentLocale);
        System.out.println(bundle.getString("lang.changed"));
    }

    private static void processFile(Scanner scanner, boolean encrypt) {
        System.out.print(bundle.getString("file.input"));
        String inputPath = scanner.nextLine().trim();

        System.out.print(bundle.getString("file.output"));
        String outputPath = scanner.nextLine().trim();

        System.out.print(bundle.getString("file.key"));
        String keyStr = scanner.nextLine();
        if (keyStr.isEmpty()) {
            logger.warning("Користувач залишив ключ порожнім, використано ключ за замовчуванням 'A'.");
            keyStr = "A";
        }
        int key = keyStr.charAt(0);

        logger.info((encrypt ? "Початок шифрування" : "Початок дешифрування") + " файлу: " + inputPath);

        try (InputStream in = new BufferedInputStream(new FileInputStream(inputPath));
             OutputStream out = new BufferedOutputStream(new FileOutputStream(outputPath))) {

            int b;
            while ((b = in.read()) != -1) {
                int transformed = encrypt ? (b + key) : (b - key);
                out.write(transformed);
            }

            String successMsg = MessageFormat.format(bundle.getString("file.success"), outputPath);
            System.out.println(successMsg);
            logger.info("Операція успішно завершена для файлу: " + outputPath);

        } catch (IOException e) {
            logger.log(Level.SEVERE, "Критична помилка вводу-виводу при обробці файлу: " + inputPath, e);
            String errorMsg = MessageFormat.format(bundle.getString("file.error"), e.getMessage());
            System.out.println(errorMsg);
        }
    }
}
