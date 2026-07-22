import java.util.Scanner;

public class Project {


    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Name : ");
        String name = sc.nextLine();
        String name2 = name
                .trim()
                .toLowerCase();


        System.out.print("Surname : ");
        String surname = sc.nextLine();
        String surname2 = surname
                .trim()
                .toLowerCase();

        System.out.print("Student ID : ");
        String ID = sc.nextLine();

        char faculty = ID.charAt(0);

        String facultyName;

        System.out.print("Email : ");
        String email = sc.nextLine();


        System.out.print("Phone number : ");
        String number = sc.nextLine();
        String number2 = number.substring(4);

        System.out.print("Password : ");
        String password = sc.nextLine();


        if (password.length() >= 11) {
            System.out.println("==========STUDENT CARD=========");
            System.out.printf("Name : %s%n", name2);
            System.out.printf("Surname : %s%n", surname2);
            switch (faculty) {
                case 'S':
                    facultyName = "Software Engineering";
                    break;
                case 'C':
                    facultyName = "Cyber Security";
                    break;
                case 'B':
                    facultyName = "Business";
                    break;
                default:
                    facultyName = "Unknown Faculty";
            }

            int index = email.indexOf('@');

            if (index != -1) {
                String username = email.substring(0, index);
                System.out.println("Email  : " +username + "@sharda.uz");
            } else {
                System.out.println("Email noto'g'ri kiritilgan!");
            }
            System.out.printf("Faculty : %s%n" ,facultyName);
            System.out.printf("Phone Number : %s%n",number2);
            System.out.printf("Password to'g'ri :  " + password.length());
        } else {
            System.out.print("Password qaytatan urinib ko'ring! : " + password.length());
        }


    }
}