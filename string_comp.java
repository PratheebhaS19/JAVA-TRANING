package Day7;

public class string_comp {
    public static void main(String[] args){
        String s1="java";
        String s2="ABC";
        String s3="java";
        String s4=new String("java");
        String s5=new String("python");

        System.out.println(s1.equals(s1==s2));
        System.out.println(s1.equals(s1==s4));
        System.out.println(s1.equals(s1.equals(s3)));
        System.out.println(s1.equals(s1.equals(s5)));
    }
}
