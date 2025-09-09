package DSA.Strings;

public class CalVowelsandcons {
    public static boolean isvowel(char ch){
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
            return true;
        }else{
            return false;
        }
    }

    public static void main(String[] args) {
        String s ="Soutik pratihar";
        int vol = 0;
        int cons = 0;
        int n= s.length();
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if(isvowel(ch)==true) vol++;
            else cons++;
        }
        System.out.println("number of vowels:"+vol);
        System.out.print("Number of consonant:"+cons);
    }
}
