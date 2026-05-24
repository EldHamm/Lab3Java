package lr3;

import java.util.Scanner;

public class Task3 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите количество чисел:");
        int count = in.nextInt();

        int first = 1;
        int second = 1;

        System.out.println("Последовательность Фибоначчи:");

        for (int i = 1; i <= count; i++) {
            if (i == 1 || i == 2) {
                System.out.println(1);
            } else {
                int next = first + second;
                System.out.println(next);

                first = second;
                second = next;
            }
        }

        in.close();
    }
}