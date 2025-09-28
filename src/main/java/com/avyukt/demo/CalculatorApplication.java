package com.avyukt.demo;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Objects;
import java.util.Scanner;

@SpringBootApplication
public class CalculatorApplication {

    public static void main(String[] args) {
        System.out.println("Let's calculate!");
        boolean exit = false;
        while (!exit) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter the first number : ");
            int number1 = Integer.parseInt(scanner.next());

            System.out.println("Enter the second number : ");
            int number2 = Integer.parseInt(scanner.next());

            System.out.println("The numbers entered are : " + number1 + " and " + number2 + ".");

            System.out.println("what would you like to do?");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");

            int choice = Integer.parseInt(scanner.next());
            System.out.println("Your choice is option :" + choice);

            int result = 0;
            switch (choice) {
                case 1:
                    result = number1 + number2;
                    break;
                case 2:
                    result = number1 - number2;
                    break;
                case 3:
                    result = number1 * number2;
                    break;
                case 4:
                    if (number2 != 0) {
                        result = number1 / number2;
                    }

            }

            if (number2 == 0) {
                System.out.println("You Gopu Gopal. Can not divide by zero. You don't know maths or what");
            } else {
                System.out.println("The result is : " + result);
            }
            System.out.println("Do you want to continue? (Y/N) ");
            String exitChoice = scanner.next();
            if (Objects.equals(exitChoice.toUpperCase(), "N")) {
                exit = true;
            }

        }
        //SpringApplication.run(CalculatorApplication.class, args);
    }

}
