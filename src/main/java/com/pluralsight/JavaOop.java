package com.pluralsight;

import java.util.Scanner;

public class JavaOop {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("What is the first number? ");
        double firstNumber = scanner.nextDouble();
        System.out.println("What is the second number? ");
        double secondNumber = scanner.nextDouble();
        System.out.println("What is the third number? ");
        double thirdNumber = scanner.nextDouble();

        double[] numbers = {firstNumber,secondNumber,thirdNumber};
        System.out.println("Average is: "+calculateAverage(numbers));

        double[] numbers2 = {54,98,63};
        System.out.println("Average is: "+calculateAverage(numbers2));

    }

    public static double calculateAverage(double[] nums){
        double sum = nums[0]+nums[1]+nums[2];
        return sum/ nums.length;
    }
}
