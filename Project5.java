import java.util.Scanner;

public class Project5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Car Number: ");
        String car = sc.nextLine();

        System.out.println("Region : " + car.substring(0,2));
        System.out.println("Letter : " + car.charAt(2));
        System.out.println("Number : " + car.substring(3,6));
        System.out.println("Series : " + car.substring(6));
    }
}