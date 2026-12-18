
package Day9;

public class excercise3 {

    public void display() {
        int age = 20;
        System.out.println(age);
    }

    public static void main(String[] args) {

        // Creating object
        excercise3 obj = new excercise3();

        // Calling object method
        obj.display();
    }
}

class student {
    String name;

    void display() {
        System.out.println(name);
    }
}
