import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner input = new Scanner(System.in);

        File file = new File("C:\\Users\\Vincents Reaver\\IdeaProject\\project 3\\src\\passwords.txt");
        Scanner fileIn = new Scanner(file);

        String[] app = new String[50];
        String[] login = new String[50];
        String[] password = new String[50];

        int count = 0;

        while (fileIn.hasNextLine()) {
            String line = fileIn.nextLine();
            Scanner lineScan = new Scanner(line);

            app[count] = lineScan.next();
            login[count] = lineScan.next();
            password[count] = lineScan.next();

            count++;
            lineScan.close();
        }

        System.out.println();
        System.out.println("1. Look up");
        System.out.println("2. Add");
        System.out.println("3. Update password");
        System.out.print("Choice: ");
        int choice = input.nextInt();
        input.nextLine();

        if (choice == 1) {
            System.out.print("Enter app name: ");
            String search = input.nextLine();

            for (int i = 0; i < count; i++) {
                if (app[i].toUpperCase().equals(search.toUpperCase())) {
                    System.out.println("Login: " + login[i]);
                    System.out.println("Password: " + password[i]);
                    if (password[i].length() >= 8) {
                        System.out.println("Password is valid");
                    } else {
                        System.out.println("Password is invalid");
                    }
                }
            }
        }

        if (choice == 2) {
            System.out.print("Enter app name: ");
            app[count] = input.nextLine();

            System.out.print("Enter login: ");
            login[count] = input.nextLine();

            System.out.print("Enter password: ");
            String newPass = input.nextLine();

            if (newPass.length() >= 8) {
                password[count] = newPass;
                count++;
                System.out.println("Added");
            } else {
                System.out.println("Weak password");
            }
        }

        if (choice == 3) {
            System.out.print("Enter app name: ");
            String search = input.nextLine();

            for (int i = 0; i < count; i++) {
                if (app[i].toUpperCase().equals(search.toUpperCase())) {
                    System.out.print("Enter new password: ");
                    String newPass = input.nextLine();

                    if (newPass.length() >= 8) {
                        password[i] = newPass;
                        System.out.println("Password updated");
                    } else {
                        System.out.println("Weak password");
                    }
                }
            }
        }

        fileIn.close();
        input.close();
    }
}