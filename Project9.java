import java.util.Scanner;

public class Project9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("First Name: ");
        String first = sc.nextLine();

        System.out.print("Last Name: ");
        String last = sc.nextLine();

        System.out.println(first.charAt(0) + last.toUpperCase());

        System.out.println(first.substring(0,5) + "_2002");

        System.out.println(first.substring(0,1).toLowerCase()
                + "." + last.toLowerCase());

        System.out.println(first.substring(0,1).toUpperCase()
                + "." + last);
    }
}