package com.codegym.lession04.exercise_lession04;

public class fan {
    final static int SLOW = 1, MEDIUM =2;
    final static int FAST =3;
    private int speed = SLOW;
    private boolean onOf = false;
    private double radius  = 5;
    private String color = "blue";

    public fan(int speed, boolean onOf, double radius, String color){
        this.speed = speed;
        this.onOf = onOf;
        this.radius = radius;
        this.color = color;
    }

    public int getSLOW() {
        return SLOW;
    }

    public int getMEDIUM() {
        return MEDIUM;
    }

    public int getFAST() {
        return FAST;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public boolean isOnOf() {
        return onOf;
    }

    public void setOnOf(boolean onOf) {
        this.onOf = onOf;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
       if (onOf) {
          return speed + " " + color + " " + radius + " fan is on";  
       }else{
        
            return color + " " + radius + " fan is off";
        }
    }
    public static void main(String[] args) {
         fan myFan = new fan(fan.MEDIUM, true, 7.5, "yellow");
         System.out.println(myFan);
    }
    
}
