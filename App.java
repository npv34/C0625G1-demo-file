import src.UserManager;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1. Show data");
            System.out.println("2. Add user");
            System.out.println("0. Exit");
            System.out.println("Choose an option: ");
            int option = scanner.nextInt();
            if (option == 0) {
                break;
            }

            switch (option) {
                case 1:
                    UserManager.showData();
                    break;
                case 2:
                    UserManager.addUser();
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }

    }
}
