import java.util.Scanner;

public class Project6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Phone: ");
        String phone = sc.nextLine();

        phone = phone.replace("+998 ","");
        phone = phone.replace(" ","");

        System.out.println("Phone      : 0" + phone);
        System.out.println("Operator   : " + phone.substring(0,2));
        System.out.println("Length     : " + phone.length());
        System.out.println("No Spaces  : " + phone);
    }
}