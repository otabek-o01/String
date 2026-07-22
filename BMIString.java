import java.util.Scanner;

public class BMIString {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Bo'yingiz (metr): ");
        double boy = sc.nextDouble();

        System.out.print("Vazningiz (kg): ");
        double vazn = sc.nextDouble();

        double natija = vazn / (boy * boy);

        System.out.printf("Sizning BMI natijangiz: %.2f\n", natija);

        if (natija <= 18.5) {
            System.out.println("Ozg'in");
        }
        else if (natija <= 24.9) {
            System.out.println("Normal holat");
        }
        else if (natija <= 29.9) {
            System.out.println("Ortiqcha vazn");
        }
        else {
            System.out.println("Semizlik");
        }

        sc.close();
    }
}