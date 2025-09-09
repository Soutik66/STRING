package DSA.Strings;

import java.util.Scanner;

public class PrintSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int n = s.length();
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j <=n; j++) {
                System.out.println(s.substring(i, j));
            }
            System.out.println();
        }
        }
}
