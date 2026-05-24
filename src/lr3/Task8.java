package lr3;

public class Task8 {

    public static void main(String[] args) {
        int size = 10;
        char[] letters = new char[size];

        char letter = 'A';
        int index = 0;

        while (index < letters.length) {
            if (letter != 'A' && letter != 'E' && letter != 'I') {
                letters[index] = letter;
                index++;
            }

            letter++;
        }

        System.out.println("Символьный массив:");

        for (int i = 0; i < letters.length; i++) {
            System.out.println("Элемент [" + i + "] = " + letters[i]);
        }
    }
}