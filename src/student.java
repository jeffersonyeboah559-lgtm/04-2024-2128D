import java.sql.SQLOutput;
import java.util.Scanner;

public class student {
    static void main() {
        Scanner input = new Scanner(System.in);

        //input
        System.out.println("Enter your name");
        String fullName = input.nextLine();

        System.out.println("Enter index number");
        String indexNumber = input.nextLine();
        System.out.println("Enter age");
        int age = input.nextInt();
        input.nextLine(); // clear buffer

        System.out.println("Enter gender");
        String gender = input.nextLine();

        System.out.println("Enter department");
        String department = input.nextLine();

        System.out.println("Enter level");
        int level = input.nextInt();

        System.out.println("Enter GPA");
        double gpa = input.nextDouble();

        // Adult status
        String adultStatus;
        if (age >= 18){
          adultStatus = "YES";
        } else {
            adultStatus = "NO";
        }
        //GPA Classification
        String academicClass;

        if (gpa >= 3.0) {
            academicClass = "Second Class Upper";
        }else if (gpa >= 2.5) {
            academicClass = "Second Class Lower";
        }else {
            academicClass = "Pass";
        }

       // Output
        System.out.println("\n===== STUDENT PROFILE");
        System.out.println("Name: " + fullName);
        System.out.println("Index: " + indexNumber);
        System.out.println("Age:" + age);
        System.out.println("Gender:" + gender);
        System.out.println("Department: " + department);
        System.out.println("Level: " + level);
        System.out.println("Gpa: " +gpa);
        System.out.println("Adult Status: " + adultStatus);
        System.out.println("Academic Class: " + academicClass);

        input.close();

    }


}
