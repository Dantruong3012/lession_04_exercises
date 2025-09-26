package com.codegym.lession04.exercise_lession04;

import com.codegym.lession04.class_object.manageStudent;
import java.util.Scanner;;

public class rectangle {
    // Tính diện tích và chu vi hình chữ nhật 
   private double width;
   private double length;
    public rectangle(double width, double length){
        this.width = width;
        this.length = length;
    }

    public double getArea(){
        return this.width * this.length;
    }

    public double getPerimetter(){
        return (this.width + this.length) * 2;
    }

    public static void main(String[] args) {
        final Scanner sc = new Scanner(System.in);
        System.out.print("Please enter the width: ");
        double width = sc.nextDouble();
        System.out.print("Please enter the lengith: ");
        double length = sc.nextDouble();
        rectangle rectangle = new rectangle(width, length);
        System.out.println(rectangle.getArea());
        System.out.println(rectangle.getPerimetter());
    }
    
}
