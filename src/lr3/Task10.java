package lr3;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Task10 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Введите размер массива:");
        int size = in.nextInt();

        int[] nums = new int[size];

        System.out.println("Исходный массив:");
        for (int i = 0; i < nums.length; i++) {
            nums[i] = random.nextInt(100);
            System.out.println("Элемент [" + i + "] = " + nums[i]);
        }

        Arrays.sort(nums);

        System.out.println("Массив после сортировки по убыванию:");
        for (int i = nums.length - 1; i >= 0; i--) {
            System.out.println(nums[i]);
        }

        in.close();
    }
}