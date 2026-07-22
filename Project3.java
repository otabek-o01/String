import java.util.Scanner;

public class Project3 {

    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);


        System.out.print("Book management : ");
        String book = sc.nextLine();

        int index = book.indexOf(".uz");

        if(book.length() >= book.length()){
            System.out.print(book  + " "+ book.length());
            System.out.print(book.substring(0, index));
            System.out.print(book.substring(0,index));
        }else {
            System.out.print("kitob nomini boshqatan yozing oxirgi xarfi .uz bilan boshlanishi kerak  ");
        }
    }
}
