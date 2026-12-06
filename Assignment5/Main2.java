import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String password;

        System.out.print("Enter password: ");
        password = input.nextLine();

        while (!password.equals("Mlaz004")) {

            System.out.println("Incorrect password!");

            System.out.print("Enter password: ");
            password = input.nextLine();
        }

        System.out.println("Correct password!");

        input.close();
    }
}