import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        String s = sc.next();
 
        int no_of_upper = 0;
        int no_of_lower = 0;
 
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
 
            if (Character.isUpperCase(ch)) {
                no_of_upper++;
            } else {
                no_of_lower++;
            }
        }
 
        if (no_of_lower == no_of_upper) {
            s = s.toLowerCase();
        } else if (no_of_upper > no_of_lower) {
            s = s.toUpperCase();
        } else {
            s = s.toLowerCase();
        }
 
        System.out.println(s);
 
        sc.close();
    }
}