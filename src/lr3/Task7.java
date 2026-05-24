package lr3;

public class Task7 {

    public static void main(String[] args) {
        int size = 10;
        char[] letters = new char[size];

        char letter = 'a';

        for (int i = 0; i < letters.length; i++) {
            letters[i] = letter;
            letter += 2;
        }

        System.out.println("Массив в прямом порядке:");
        for (int i = 0; i < letters.length; i++) {
            System.out.println("Элемент [" + i + "] = " + letters[i]);
        }

        System.out.println("Массив в обратном порядке:");
        for (int i = letters.length - 1; i >= 0; i--) {
            System.out.println("Элемент [" + i + "] = " + letters[i]);
        }
    }
}