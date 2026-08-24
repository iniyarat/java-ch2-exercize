/*  Program: This is the name of the program

*   Programmer: Iniya Rathinakumar

*   Date: August 22nd, 2026

*   Purpose: What does the code do? - Prompts the user to enter the width and height of a rectangle and displays the perimeter, area, and the length of diagonal.

*/

import java.util.Scanner;

public class Rectangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the width and height of a rectangle: ");
        double width = input.nextDouble();
        double height = input.nextDouble();

        double perimeter = 2 * (width + height);
        double area = width * height;
        double diagonal = Math.sqrt(width * width + height * height);

        System.out.println("The perimeter is " + perimeter);
        System.out.println("The area is " + area);
        System.out.println("The length of the diagonal is " + diagonal);
    }
}