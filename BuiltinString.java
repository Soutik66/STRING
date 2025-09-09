package DSA.Strings;

public class BuiltinString {
    public static void main(String[] args) {
        String s = "soutik pratihar";
        System.out.println(s.charAt(5));//to find character at an index..
        System.out.println(s.charAt(7));
        int n = s.length();//for length..
        System.out.println(n);
        //for find the index of an char...
        System.out.println(s.indexOf('p'));
        //if there is a multiple char in  a string then the index of first char will be fetch..
        // ex-s="sous",,here,s.indexOf('s')=0;
        // If a char is not present in a string then the index of that charr will be -1;

        // compareTo() is used to compare 2 given strings lexographically(dicanatory wise compare.)..
        String a = " afc";
        String b = "abc";
        System.out.println(a.compareTo(b));

        String c ="soutik pratihar is good boy.";
        System.out.println(c.contains("out"));
        System.out.println(c.startsWith("sou"));
        
        // Lower case upper case...
        String k = "SOUTIK Pratihar is a GOOD BOY.. ";
        System.out.println(k.toLowerCase());
        // Upper case ..
        System.out.println(k.toUpperCase());


        // Add strings.
        String m ="abc";
        String N="xyz";
        System.out.println(m.concat(N));
        m = m.concat(N);
        System.out.println(m);
    }
}
