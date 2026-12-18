package Day9;

public class exercise4 {
    static void change(int a){
        a=20;
        System.out.println("Indside Method:"+a);
    }
    public static void main(String[] args){
        int a=10;
        System.out.println("Before Method:"+a);
        change(a);
        System.out.println("After Method:"+a);
    }
}
