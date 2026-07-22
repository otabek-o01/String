import java.util.Scanner;

public class Project8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Password: ");
        String pass = sc.nextLine();

        if(pass.length() < 8){
            System.out.println("Password 8 ta belgidan kam.");
        }else{
            System.out.println("Password yetarli.");
        }

        System.out.println("First Char : " + pass.charAt(0));
        System.out.println("Last Char  : " + pass.charAt(pass.length()-1));
        System.out.println("Upper      : " + pass.toUpperCase());
        System.out.println("Lower      : " + pass.toLowerCase());
    }
}