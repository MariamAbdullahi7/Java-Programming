package lecturerarks;

import java.util.Scanner;

public class LecturerMarks {
    public static void main(String[] args) {
        computeAverage();
    }

    public static void computeAverage() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks for Java Programming: ");
        int java = sc.nextInt();

        System.out.print("Enter marks for Networking: ");
        int networking = sc.nextInt();

        System.out.print("Enter marks for Maths: ");
        int maths = sc.nextInt();

        double average = (java + networking + maths) / 3.0;

        System.out.println("Marks for Java Programming is: " + java);
        System.out.println("Marks for Networking is: " + networking);
        System.out.println("Marks for Maths is: " + maths);
        System.out.println("The average is: " + average);
    }
}
