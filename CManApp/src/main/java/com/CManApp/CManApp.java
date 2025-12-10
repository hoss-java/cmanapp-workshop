package com.CManApp;

import java.io.PrintStream;
import java.io.InputStream;
import java.io.OutputStream;

import java.util.Scanner;

import com.CManApp.lib.ExpressionParser;

    public class CManApp {

        public static void main(String[] args) {
            expressionManager(System.in, System.out,args);
        }

    public static void expressionManager(InputStream in, PrintStream out, String[] args) {
        ExpressionParser myExpressionParser = new ExpressionParser();
        Scanner scanner = new Scanner(in);
        String input;

        out.println("Welcome to the Interactive Contact Manager!");
        //out.println("Enter an command o evaluate or type 'exit' to quit:");

        while (true) {
            out.print("> ");
            if (!scanner.hasNextLine()) break;
            input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            try {
                double result = myExpressionParser.evaluate(input);
                out.println("Result: " + result);
            } catch (Exception e) {
                out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
        out.println("Thank you for using the contact manager. Goodbye!");
    }
}
