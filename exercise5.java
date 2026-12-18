package Day9;

class student{
    String name;
}

public class exercise5 {
    static void changeName(student s){
        s.name="Yasim";
    }
    public static void main(String[] args){
        student s1=new student();
        s1.name="steve";
        System.out.println("Before Method:"+s1.name);
        changeName(s1);
        System.out.println("After Method:"+s1.name);
    }
}

