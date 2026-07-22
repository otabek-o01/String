import java.util.Scanner;

public class Project2 {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Username : ");
        String username = sc.nextLine();

        String username2 = username
                .trim()
                .toLowerCase();
        char username3 = username2.charAt(0);


        System.out.print("Password : ");
        String password = sc.nextLine();

        if(password.length() >= 6){
            System.out.printf("Password To'g'ri %s%n",password.length());
        }else {
            System.out.printf("Password Noto'g'ri  %s%n",password.length());
        }

        System.out.printf("Naijta  = %s%n", username2);
        System.out.printf("Naijta  = %s", username3);


    }
}
