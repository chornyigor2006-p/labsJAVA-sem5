import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class EnglishToUkrainianTranslator {
    private final Map<String, String> dictionary;

    public EnglishToUkrainianTranslator() {
        this.dictionary = new HashMap<>();
    }

    public void addWord(String englishWord, String ukrainianWord) {
        if (englishWord != null && ukrainianWord != null && !englishWord.isBlank() && !ukrainianWord.isBlank()) {
            dictionary.put(englishWord.trim().toLowerCase(), ukrainianWord.trim().toLowerCase());
        }
    }

    public String translatePhrase(String phrase) {
        if (phrase == null || phrase.isBlank()) {
            return "";
        }
        Pattern wordPattern = Pattern.compile("[a-zA-Z']+");
        Matcher matcher = wordPattern.matcher(phrase);
        StringBuilder translatedResult = new StringBuilder();

        while (matcher.find()) {
            String originalWord = matcher.group();
            String lowerCaseWord = originalWord.toLowerCase();

            String translation = dictionary.getOrDefault(lowerCaseWord, "[" + originalWord + "]");

            if (Character.isUpperCase(originalWord.charAt(0)) && !translation.startsWith("[")) {
                translation = Character.toUpperCase(translation.charAt(0)) + translation.substring(1);
            }

            matcher.appendReplacement(translatedResult, Matcher.quoteReplacement(translation));
        }
        matcher.appendTail(translatedResult);

        return translatedResult.toString();
    }

    public int getDictionarySize() {
        return dictionary.size();
    }
}

class RedBlackTree {
    private static final boolean RED = true;
    private static final boolean BLACK = false;

    private static class Node {
        int key;
        Node left, right, parent;
        boolean color;

        Node(int key) {
            this.key = key;
            this.color = RED; 
        }
    }

    private Node root;

    public void insert(int key) {
        Node newNode = new Node(key);
        if (root == null) {
            root = newNode;
            root.color = BLACK;
            return;
        }

        Node current = root;
        Node parent = null;

        while (current != null) {
            parent = current;
            if (key < current.key) {
                current = current.left;
            } else if (key > current.key) {
                current = current.right;
            } else {
                return;
            }
        }

        newNode.parent = parent;
        if (key < parent.key) {
            parent.left = newNode;
        } else {
            parent.right = newNode;
        }

        fixInsert(newNode);
    }

    private void fixInsert(Node node) {
        while (node != root && node.parent.color == RED) {
            Node parent = node.parent;
            Node grandparent = parent.parent;

            if (parent == grandparent.left) {
                Node uncle = grandparent.right;
                if (uncle != null && uncle.color == RED) {
                    parent.color = BLACK;
                    uncle.color = BLACK;
                    grandparent.color = RED;
                    node = grandparent;
                } else {
                    if (node == parent.right) {
                        node = parent;
                        rotateLeft(node);
                        parent = node.parent;
                        grandparent = parent.parent;
                    }
                    parent.color = BLACK;
                    grandparent.color = RED;
                    rotateRight(grandparent);
                }
            } else {
                Node uncle = grandparent.left;
                if (uncle != null && uncle.color == RED) {
                    parent.color = BLACK;
                    uncle.color = BLACK;
                    grandparent.color = RED;
                    node = grandparent;
                } else {
                    if (node == parent.left) {
                        node = parent;
                        rotateRight(node);
                        parent = node.parent;
                        grandparent = parent.parent;
                    }
                    parent.color = BLACK;
                    grandparent.color = RED;
                    rotateLeft(grandparent);
                }
            }
        }
        root.color = BLACK; 
    }

    public void inOrderTraversal() {
        System.out.print("Обхід дерева (In-Order, за зростанням): ");
        inOrderHelper(root);
        System.out.println();
    }

    private void inOrderHelper(Node node) {
        if (node != null) {
            inOrderHelper(node.left);
            System.out.print(node.key + "(" + (node.color == RED ? "R" : "B") + ") ");
            inOrderHelper(node.right);
        }
    }

    public boolean delete(int key) {
        Node target = searchNode(root, key);
        if (target == null) {
            return false;
        }
        deleteNode(target);
        return true;
    }

    private Node searchNode(Node node, int key) {
        while (node != null) {
            if (key < node.key) node = node.left;
            else if (key > node.key) node = node.right;
            else return node;
        }
        return null;
    }

    private void deleteNode(Node z) {
        Node y = z;
        Node x;
        Node xParent;
        boolean yOriginalColor = y.color;

        if (z.left == null) {
            x = z.right;
            xParent = z.parent;
            transplant(z, z.right);
        } else if (z.right == null) {
            x = z.left;
            xParent = z.parent;
            transplant(z, z.left);
        } else {
            y = minimum(z.right);
            yOriginalColor = y.color;
            x = y.right;
            if (y.parent == z) {
                xParent = y;
            } else {
                xParent = y.parent;
                transplant(y, y.right);
                y.right = z.right;
                y.right.parent = y;
            }
            transplant(z, y);
            y.left = z.left;
            y.left.parent = y;
            y.color = z.color;
        }

        if (yOriginalColor == BLACK) {
            fixDelete(x, xParent);
        }
    }

    private void fixDelete(Node x, Node parent) {
        while (x != root && getColor(x) == BLACK) {
            if (x == parent.left) {
                Node sibling = parent.right;
                if (getColor(sibling) == RED) {
                    sibling.color = BLACK;
                    parent.color = RED;
                    rotateLeft(parent);
                    sibling = parent.right;
                }
                if (getColor(sibling.left) == BLACK && getColor(sibling.right) == BLACK) {
                    sibling.color = RED;
                    x = parent;
                    parent = x.parent;
                } else {
                    if (getColor(sibling.right) == BLACK) {
                        if (sibling.left != null) sibling.left.color = BLACK;
                        sibling.color = RED;
                        rotateRight(sibling);
                        sibling = parent.right;
                    }
                    sibling.color = parent.color;
                    parent.color = BLACK;
                    if (sibling.right != null) sibling.right.color = BLACK;
                    rotateLeft(parent);
                    x = root;
                }
            } else {
                Node sibling = parent.left;
                if (getColor(sibling) == RED) {
                    sibling.color = BLACK;
                    parent.color = RED;
                    rotateRight(parent);
                    sibling = parent.left;
                }
                if (getColor(sibling.right) == BLACK && getColor(sibling.left) == BLACK) {
                    sibling.color = RED;
                    x = parent;
                    parent = x.parent;
                } else {
                    if (getColor(sibling.left) == BLACK) {
                        if (sibling.right != null) sibling.right.color = BLACK;
                        sibling.color = RED;
                        rotateLeft(sibling);
                        sibling = parent.left;
                    }
                    sibling.color = parent.color;
                    parent.color = BLACK;
                    if (sibling.left != null) sibling.left.color = BLACK;
                    rotateRight(parent);
                    x = root;
                }
            }
        }
        if (x != null) x.color = BLACK;
    }

    private void transplant(Node u, Node v) {
        if (u.parent == null) root = v;
        else if (u == u.parent.left) u.parent.left = v;
        else u.parent.right = v;
        if (v != null) v.parent = u.parent;
    }

    private Node minimum(Node node) {
        while (node.left != null) node = node.left;
        return node;
    }

    private boolean getColor(Node node) {
        return node == null ? BLACK : node.color; // null-листки завжди чорні
    }

    private void rotateLeft(Node x) {
        Node y = x.right;
        x.right = y.left;
        if (y.left != null) y.left.parent = x;
        y.parent = x.parent;
        if (x.parent == null) root = y;
        else if (x == x.parent.left) x.parent.left = y;
        else x.parent.right = y;
        y.left = x;
        x.parent = y;
    }

    private void rotateRight(Node y) {
        Node x = y.left;
        y.left = x.right;
        if (x.right != null) x.right.parent = y;
        x.parent = y.parent;
        if (y.parent == null) root = x;
        else if (y == y.parent.right) y.parent.right = x;
        else y.parent.left = x;
        x.right = y;
        y.parent = x;
    }

    public void printTree() {
        System.out.println("\nСтруктура червоно-чорного дерева ([R] - червоний, [B] - чорний):");
        if (root == null) {
            System.out.println("(дерево порожнє)");
            return;
        }
        printTreeHelper(root, "", true);
    }

    private void printTreeHelper(Node node, String prefix, boolean isTail) {
        if (node == null) return;

        if (node.right != null) {
            printTreeHelper(node.right, prefix + (isTail ? "│   " : "    "), false);
        }

        String colorTag = (node.color == RED) ? "[R]" : "[B]";
        System.out.println(prefix + (isTail ? "└── " : "┌── ") + node.key + " " + colorTag);

        if (node.left != null) {
            printTreeHelper(node.left, prefix + (isTail ? "    " : "│   "), true);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, System.console() != null ? System.console().charset() : java.nio.charset.Charset.defaultCharset());

        while (true) {
            System.out.println("\n================ ГОЛОВНЕ МЕНЮ ================");
            System.out.println("1. Консольний перекладач (EN -> UA)");
            System.out.println("2. Червоно-чорне дерево (Red-Black Tree)");
            System.out.println("0. Вихід");
            System.out.print("Оберіть пункт меню: ");

            String menuChoice = scanner.nextLine().trim();

            switch (menuChoice) {
                case "1" -> runTranslator(scanner);
                case "2" -> runRedBlackTreeDemo(scanner);
                case "0" -> {
                    System.out.println("Завершення роботи.");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Невірний вибір. Введіть 1, 2 або 0.");
            }
        }
    }

    private static void runTranslator(Scanner scanner) {
        EnglishToUkrainianTranslator translator = new EnglishToUkrainianTranslator();

        translator.addWord("hello", "привіт");
        translator.addWord("world", "світ");
        translator.addWord("i", "я");
        translator.addWord("love", "люблю");
        translator.addWord("programming", "програмування");
        translator.addWord("java", "джава");
        translator.addWord("is", "є");
        translator.addWord("a", "");
        translator.addWord("great", "чудова");
        translator.addWord("language", "мова");
        translator.addWord("cat", "кіт");
        translator.addWord("dog", "собака");
        translator.addWord("and", "і");

        System.out.println("\n=== Консольний перекладач (EN -> UA) ===");
        System.out.println("У базовому словнику вже є " + translator.getDictionarySize() + " слів.");

        System.out.println("\nБажаєте додати нові слова до словника? (так / ні):");
        String choice = scanner.nextLine().trim().toLowerCase();

        if (choice.equals("так") || choice.equals("yes") || choice.equals("y") || choice.equals("+")) {
            System.out.println("Вводьте пари слів. Для завершення введення натисніть Enter на порожньому рядку.");
            while (true) {
                System.out.print("Англійське слово: ");
                String enWord = scanner.nextLine().trim();
                if (enWord.isEmpty()) break;

                System.out.print("Український переклад: ");
                String uaWord = scanner.nextLine().trim();
                if (uaWord.isEmpty()) {
                    System.out.println("Переклад не може бути порожнім. Спробуйте ще раз.");
                    continue;
                }

                translator.addWord(enWord, uaWord);
                System.out.println("Додано: " + enWord + " -> " + uaWord);
            }
        }

        System.out.println("\nВведіть фразу англійською мовою для перекладу:");
        String inputPhrase = scanner.nextLine();

        String translatedPhrase = translator.translatePhrase(inputPhrase);

        System.out.println("\nОригінал: " + inputPhrase);
        System.out.println("Переклад: " + translatedPhrase.replaceAll("\\s+", " ").trim());
    }

    private static void runRedBlackTreeDemo(Scanner scanner) {
        RedBlackTree tree = new RedBlackTree();
        Random random = new Random();

        System.out.println("\n=== Червоно-чорне дерево ===");
        System.out.println("Оберіть спосіб наповнення дерева:");
        System.out.println("1. Масив випадкових чисел (довільний порядок)");
        System.out.println("2. Впорядкований за зростанням масив випадкових чисел");
        System.out.println("3. Введення чисел вручну з клавіатури");
        System.out.print("Ваш вибір: ");
        String mode = scanner.nextLine().trim();

        if (mode.equals("1") || mode.equals("2")) {
            System.out.print("Введіть кількість елементів (наприклад, 10): ");
            int count;
            try {
                count = Integer.parseInt(scanner.nextLine().trim());
                if (count <= 0) count = 10;
            } catch (NumberFormatException e) {
                count = 10;
            }

            int[] numbers = new int[count];
            for (int i = 0; i < count; i++) {
                numbers[i] = random.nextInt(100) + 1; // числа від 1 до 100
            }

            if (mode.equals("2")) {
                Arrays.sort(numbers);
            }

            System.out.println("Порядок додавання елементів: " + Arrays.toString(numbers));
            for (int num : numbers) {
                tree.insert(num);
            }
        } else if (mode.equals("3")) {
            System.out.println("Вводьте цілі числа через пробіл (наприклад: 15 8 23 4 11 42):");
            String[] parts = scanner.nextLine().trim().split("\\s+");
            for (String part : parts) {
                try {
                    tree.insert(Integer.parseInt(part));
                } catch (NumberFormatException ignored) {
                }
            }
        } else {
            System.out.println("Невірний вибір.");
            return;
        }

        tree.printTree();
        tree.inOrderTraversal();

        while (true) {
            System.out.println("\nДії з деревом: [1] Додати вузол | [2] Видалити вузол | [0] Повернутися в меню");
            System.out.print("Вибір: ");
            String action = scanner.nextLine().trim();

            if (action.equals("1")) {
                System.out.print("Введіть число для додавання: ");
                try {
                    int val = Integer.parseInt(scanner.nextLine().trim());
                    tree.insert(val);
                    tree.printTree();
                    tree.inOrderTraversal();
                } catch (NumberFormatException e) {
                    System.out.println("Некоректне число.");
                }
            } else if (action.equals("2")) {
                System.out.print("Введіть число для видалення: ");
                try {
                    int val = Integer.parseInt(scanner.nextLine().trim());
                    if (tree.delete(val)) {
                        System.out.println("Вузол " + val + " видалено.");
                        tree.printTree();
                        tree.inOrderTraversal();
                    } else {
                        System.out.println("Вузол " + val + " не знайдено у дереві.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Некоректне число.");
                }
            } else if (action.equals("0")) {
                break;
            }
        }
    }
}
