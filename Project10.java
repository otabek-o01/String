import java.util.Scanner;

public class Project10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Passport: ");
        String passport = sc.nextLine();

        System.out.print("Phone: ");
        String phone = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.println("\n------ INFORMATION ------");

        System.out.println("Name : " + name.toUpperCase());

        System.out.println("Passport : " + passport.toUpperCase());

        System.out.println("Phone : " + phone.replace(" ",""));

        System.out.println("Email : " + email.toLowerCase());

        System.out.println("Email Username : "
                + email.substring(0,email.indexOf("@")));

        System.out.println("Email Domain : "
                + email.substring(email.indexOf("@")+1));

        System.out.println("Name Length : " + name.length());

        System.out.println("First Letter : " + name.charAt(0));
    }
}