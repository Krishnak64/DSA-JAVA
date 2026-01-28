
public class ClassesAndObject {

    public static void main(String[] args) { // main method
        Pen p1 = new Pen(); // creating an object of Pen class , new keybord is use for dynamic memory allocation
        p1.setColor("blue"); // calling the setColor method
        System.out.println(p1.color); // accessing the color property of the Pen object
        p1.setTip(5); // calling the setTip method
        System.out.println(p1.tip); // accessing the tip property of the Pen object
        // p1.setColor("red");
        p1.color = "red"; // changing the color property of the Pen object
        System.out.println(p1.color);

        BankAccount p2 = new BankAccount(); // creating an object of BankAccount class

        //p2.password = "badjd"; // this will give an error because password is private and we cannot access it outside the class
        p2.setPassword("krishna"); // calling the setPassword method

        Pen1 p3 = new Pen1();
        p3.setColor("green"); // calling the setColor method
        System.out.println(p3.getColor()); // accessing the color property of the Pen object
        p3.setTip(10); // calling the setTip method
        System.out.println(p3.getTip()); // accessing the tip property of the Pen object
    }
}

class BankAccount {

    public String name;
    private String password; //private is use within the class only and we cannot access it outside the class

    public void setPassword(String newPassword) {
        password = newPassword;
    }
}

class Pen {

    String color;
    int tip;

    void setColor(String newColor) {
        color = newColor;
    }

    void setTip(int newTip) {
        tip = newTip;
    }
}

class Pen1 {

    private String color;
    private int tip;

    // getter and setter method are use to access the private properties in the main function
    String getColor() {
        return this.color; // this keyword is use to refer the current object 
    }

    int getTip() {
        return this.tip;
    }

    void setColor(String newColor) {
        color = newColor;
    }

    void setTip(int newTip) {
        tip = newTip;
    }
}

class Student {

    String name;
    int age;
    float percentage;

    void calculatePercentage(int physics, int chemistry, int maths) {
        percentage = (physics + chemistry + maths) / 3.0f;
    }
}
