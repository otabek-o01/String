import java.util.Scanner;

public class Project7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Student ID: ");
        String id = sc.nextLine();

        char faculty = id.charAt(0);

        if(faculty=='S'){
            System.out.println("Faculty : Software Engineering");
        }else if(faculty=='C'){
            System.out.println("Faculty : Cyber Security");
        }else if(faculty=='B'){
            System.out.println("Faculty : Business");
        }

        System.out.println("Year : " + id.substring(2,4));
        System.out.println("Student Number : " + id.substring(4));
    }
}