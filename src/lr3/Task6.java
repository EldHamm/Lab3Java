package lr3;

import java.util.Scanner;

public class Task6 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите размер массива:");
        int size = in.nextInt();

        if (size <= 0) {
            System.out.println("Ошибка: размер массива должен быть больше 0");
        } else {
            int[] nums = new int[size];

            for (int i = 0; i < nums.length; i++) {
                nums[i] = 2 + i * 5;
            }

            System.out.println("Элементы массива:");
            for (int i = 0; i < nums.length; i++) {
                System.out.println("Элемент [" + i + "] = " + nums[i]);
            }
        }

        in.close();
    }
}