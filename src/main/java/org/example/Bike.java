package org.example;

public class Bike {
    private int age;
    private int rollno;

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void ride(){
        System.out.println("Ride the world");
    }
    private Engine engine;

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    private Vehicle v;

    public Bike(Vehicle v, int age) {
        this.v = v;
        this.age=age;
        System.out.println(age);
    }

//    public Vehicle getV() {
//        return v;
//    }
//
//    public void setV(Vehicle v) {
//        this.v = v;
//    }

    public void work(){
        v.move();
    }

}
