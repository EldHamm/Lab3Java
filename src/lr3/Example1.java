package lr3;

import java.util.Random;
import java.util.Scanner;

public class Example1 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Введите размер массива:");
        int size = in.nextInt();

        int[] nums = new int[size];

        System.out.println("Элементы массива:");
        for (int i = 0; i < nums.length; i++) {
            nums[i] = random.nextInt(200);
            System.out.println("Элемент массива [" + i + "] = " + nums[i]);
        }

        int min = nums[0];
        int minIndex = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < min) {
                min = nums[i];
                minIndex = i;
            }
        }

        System.out.println("Минимальное значение: " + min);
        System.out.println("Индекс минимального значения: " + minIndex);

        in.close();
    }
}