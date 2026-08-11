package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    AgeCalculator ageCalculator = new AgeCalculator();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age = scanner.nextInt();
        int yearsLeft = ageCalculator.calculateAge(age);
        System.out.print("You have " + yearsLeft + " years left until you are 100!");


    }
}