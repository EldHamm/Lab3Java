package timus;

import java.util.Scanner;

public class Task1877 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int firstCode = in.nextInt();
        int secondCode = in.nextInt();

        if (firstCode % 2 == 0 || secondCode % 2 == 1) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }

        in.close();
    }
}