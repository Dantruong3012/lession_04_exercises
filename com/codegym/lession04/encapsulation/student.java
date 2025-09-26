package com.codegym.lession04.encapsulation;

public class student {
   private int id;
   private  String name;
   private int age;
   private boolean isMarried;
    public student(int id, String name, int age, boolean isMarried){
        this.id = id;
        this.name = name;
        this.age = age;
        this.isMarried = isMarried;
    }
    public void setAge(int age){
        if (age <= 0) {
            System.out.println("the age is invaild!");
        }else{this.age = age;}
    }
    @Override
    public String toString() {
        return "student id = " + id + ", name = " + name + ", age = " + age + ", isMarried = " + isMarried;
    }
    
}
