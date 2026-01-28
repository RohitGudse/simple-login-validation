import java.util.Scanner;

public class LoginValidator {

    public static boolean validate(String username, String password) {
        return username.equals("admin") && password.equals("1234");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Username: ");
        String user = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (validate(user, pass)) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Invalid Credentials");
        }

        sc.close();
    }
}
