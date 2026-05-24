package lr3;

import java.util.Scanner;

public class Task5 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите количество чисел:");
        int count = in.nextInt();

        int sum = 0;

        for (int i = 1; i <= count; i++) {
            System.out.println("Введите число:");
            int number = in.nextInt();

            if (number % 5 == 2 || number % 3 == 1) {
                sum = sum + number;
            }
        }

        System.out.println("Сумма подходящих чисел: " + sum);

        in.close();
    }
}