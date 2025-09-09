package DSA.Strings;

public class PlusOperater {
    public static void main(String[] args) {
        String s= " abc";
        String t = "xyz";
        s=s+t;
        System.out.println(s);
        s=s+12;
        System.out.println(s);
        s=s+'v';
        System.out.println(s);
        System.out.println("abc"+10+20);
        System.out.println(10+20+"abc");
    }
}
