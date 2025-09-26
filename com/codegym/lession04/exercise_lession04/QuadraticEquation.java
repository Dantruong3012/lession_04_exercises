package com.codegym.lession04.exercise_lession04;

import java.util.Scanner;

public class QuadraticEquation {
    private double a;
    private double b;
    private double c;

    public QuadraticEquation(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    // Getters
    public double getA() { return a; }
    public double getB() { return b; }
    public double getC() { return c; }

    public double getDiscriminant() {
        return Math.pow(b, 2) - 4 * a * c;
    }

    public double getRoot1() {
        return (-b + Math.sqrt(getDiscriminant())) / (2 * a);
    }

    public double getRoot2() {
        return (-b - Math.sqrt(getDiscriminant())) / (2 * a);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter number a: ");
        double a = sc.nextDouble();
        System.out.print("Please enter number b: ");
        double b = sc.nextDouble();
        System.out.print("Please enter number c: ");
        double c = sc.nextDouble();
        sc.close();

        QuadraticEquation qe = new QuadraticEquation(a, b, c);
        double delta = qe.getDiscriminant();

        if (delta > 0) {
            System.out.println("Two roots: " + qe.getRoot1() + " and " + qe.getRoot2());
        } else if (delta == 0) {
            System.out.println("One root: " + qe.getRoot1());
        } else {
            System.out.println("The equation has no roots");
        }
    }
}

