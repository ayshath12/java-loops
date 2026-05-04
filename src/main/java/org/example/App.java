package org.example;

public class App {
    public static void main( String[] args ) {
        //If loop implementation
        int age = 23;

        if (age>=18){
            System.out.println("You are eligible for voting");
        }else {
            System.out.println("Sorry, you aren't eligible for voting");
        }

        //else-if implementation
        int mark = 45;

        if (mark>=80){
            System.out.println("First Class");
        } else if (mark >= 60) {
            System.out.println("Second class");
        }else {
            System.out.println("Sorry, you are failed. Better luck next time");
        }

        System.out.println("--------------------");
        System.out.println("FOR LOOP");
        System.out.println("--------------------");


        //for loop
        //to print the numbers from 1 to 5
        for (int i=1; i<=5; i++){
            System.out.println(i);
        }

        System.out.println("--------------------");
        System.out.println("WHILE LOOP");
        System.out.println("--------------------");

        //while loop
        //to print the numbers from 1 to 5
        int i = 1;

        while (i <= 5) {
            System.out.println(i);
            i++;
        }

        System.out.println("--------------------");
        System.out.println("DO-WHILE LOOP");
        System.out.println("--------------------");

        int j = 1;

        do {
            System.out.println(j);
            j++;
        } while (j <= -5);


        System.out.println("--------------------");
        System.out.println("BREAK LOOP");
        System.out.println("--------------------");

        //Break & Continue
        //break → stop loop
        for (int k = 1; k <= 5; k++) {
            if (k == 4) break;
            System.out.println(k);
        }

        System.out.println("--------------------");
        System.out.println("CONTINUE LOOP");
        System.out.println("--------------------");
        //continue → skip iteration
        for (int p = 1; p <= 5; p++) {
            if (p == 3) continue;
            System.out.println(p);
        }

        System.out.println("--------------------");
        System.out.println("SWITCH STATEMENT");
        System.out.println("--------------------");
        int day = 10;  //condition

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            default:
                System.out.println("Invalid day");
        }

    }
}
