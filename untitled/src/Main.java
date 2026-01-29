public class Main {
    public static void main(String[] args) {

    }
}
"""
SRP
"""
//abstract class Employee {
//    abstract void performRole();
//}
//public class Developer extends Employee{
//    @Override
//    public void performRole(){
//        System.out.println("I Develop The Code");
//    }
//}
//public class SoftwareEng extends Employee{
//    @Override
//    public void performRole(){
//        System.out.println("I Find The Code Structure");
//    }
//}
"""
OCP
"""
//class Fresh {
//    int diffLevel=25;
//
//    public int getDiffLevel() {
//        return diffLevel;
//    }
//
//}
//class Senior{
//    Fresh fresh;
//    Senior(Fresh fresh){
//
//        this.fresh=fresh;
//    }
//    int getDiffLevel(){
//        return fresh.getDiffLevel()+100;
//    }
//
//}
//class junior{
//    Fresh fresh;
//    junior(Fresh fresh){
//        this.fresh=fresh;
//
//    }
//    int getDiffLevel(){
//        return fresh.getDiffLevel()+50;
//    }
//}
"""
Liskov
"""
//class Person {
//    String address;
//    String lastName;
//
//    @Override
//    public String toString() {
//        return lastName + ", " + address;
//    }
//}
//
//class Father extends Person {
//}
//
//class Mother extends Person {
//    boolean hijab;
//}
//
//class Child extends Person {
//}
"""
Interface
"""
//interface Display
//{
//    void display();
//
//}
//interface Mouse
//{
//    void click();
//}
//class DisplayScreen implements Display
//{
//   public void display()
//    {}
//}
//class Mouse1 implements Mouse
//{
//    public void click()
//    {}
//}
"""
Dependency
"""
//interface Programming{
//    void code();
//}
//class JavaProgramming implements Programming{
//    public void code(){
//        System.out.println("Programming in Java");
//    }
//}
//class PythonProgramming implements Programming{
//    public void code(){
//        System.out.println("Programming in Python");
//    }
//}
