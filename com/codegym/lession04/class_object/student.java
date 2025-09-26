package com.codegym.lession04.class_object;

public class student {
        String name;
        int id;
        int age;
        boolean isMarried;

    public student(String name, int id, int age, boolean isMarried) {
        this.name = name;
        this.id = id;
        this.age = age;
        this.isMarried = isMarried;

    }

    @Override
    public String toString() {
    return "Student [" + id + "] name: " + name + " " + age + " " + isMarried;
    }

}
