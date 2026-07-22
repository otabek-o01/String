import java.util.Scanner;

public class Project4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Email: ");
        String email = sc.nextLine();

        int index = email.indexOf("@");

        System.out.println("Username : " + email.substring(0, index));
        System.out.println("Domain   : " + email.substring(index + 1));
        System.out.println("@ Index  : " + index);
        System.out.println("Upper    : " + email.toUpperCase());
        System.out.println("Lower    : " + email.toLowerCase());
    }
}