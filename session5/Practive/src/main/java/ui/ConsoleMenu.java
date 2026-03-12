package ui;

import java.util.Scanner;

public class ConsoleMenu {

    Scanner sc = new Scanner(System.in);

    public void start() {

        while (true) {

            System.out.println("===== FAST FOOD SYSTEM =====");

            System.out.println("1. Manage Menu");
            System.out.println("2. Create Order");
            System.out.println("3. Revenue Report");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Menu management...");
                    break;

                case 2:
                    System.out.println("Create order...");
                    break;

                case 3:
                    System.out.println("Revenue report...");
                    break;

                case 4:
                    System.exit(0);
            }

        }
    }

}