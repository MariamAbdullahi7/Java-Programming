package trianglearea;

import java.util.Scanner;

public class TriangleArea {
    double base, height, area;

    public static void main(String[] args) {
        TriangleArea obj = new TriangleArea();
        obj.getDimensions();
        obj.computeArea();
        obj.displayArea();
    }

    public void getDimensions() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base of triangle: ");
        base = sc.nextDouble();

        System.out.print("Enter height of triangle: ");
        height = sc.nextDouble();
    }

    public void computeArea() {
        area = 0.5 * base * height;
    }

    public void displayArea() {
        System.out.println("The area of the triangle is: " + area);
    }
}
