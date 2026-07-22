import java.util.Scanner;

public class Stringtahlilchi {

    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("So'z kiriting : ");
        String harf = sc.nextLine();

        System.out.println("Isim kirigizing :");
        String name = sc.nextLine();


        String natija = harf
                .trim()
                .toUpperCase()
                .substring(0,5);
        System.out.println(natija);
        System.out.printf("Natija = "+ String2(name));


    }
    public static String  String2 (String name){
        String natija2 = name
                .trim()
                .toLowerCase();
        return natija2;
    }
}
