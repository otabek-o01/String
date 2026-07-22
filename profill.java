import java.util.Scanner;

public class profill {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Familyangizni kriting : ");
        String surname = sc.nextLine();

        System.out.print("Ismingizni kirinting : ");
        String name = sc.nextLine();

        System.out.print("Qaysi shaharda yashashingizni manzilini yozing : ");
        String city = sc.nextLine();

        System.out.print("Yoshingizni kiritng : ");
         int age = sc.nextInt();

        System.out.println(" * * * * * * * * * * * * * * * * * * * * ");
        System.out.printf("Familyanigiz:  %s%n ", surname.toLowerCase());
        System.out.println(" * * * * * * * * * * * * * * * * * * * * * * ");
        System.out.printf("Ismingiz : %s%n", name.toLowerCase());
        System.out.println(" * * * * * * * * * * * * * * * * * * * * * * * *");
        System.out.printf("Yashash manziligniz : %s%n", city.toUpperCase());
        System.out.println(" * * * * * * * * * * * * * * * * * * * * * * * * * ");
        System.out.printf("Sininig yoshinigz :  %d", age);
        sc.close();

    }

}