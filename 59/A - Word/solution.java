import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        String s = sc.next();
 
        int no_of_upper = 0;
        int no_of_lower = 0;
 
        int left = 0;
        int right = s.length() - 1;
 
        while (left <= right) {
            char ch1 = s.charAt(left);
            char ch2 = s.charAt(right);
 
            if (left == right) {
                if (Character.isLowerCase(ch1)) {
                    no_of_lower++;
                } else {
                    no_of_upper++;
                }
                break;
            }
 
            if (Character.isUpperCase(ch1) && Character.isUpperCase(ch2)) {
                no_of_upper += 2;
            } else if (Character.isLowerCase(ch1) && Character.isLowerCase(ch2)) {
                no_of_lower += 2;
            } else {
                no_of_lower++;
                no_of_upper++;
            }
 
            left++;
            right--;
        }
 
        if (no_of_upper > no_of_lower) {
            s = s.toUpperCase();
        } else {
            s = s.toLowerCase();
        }
 
        System.out.println(s);
 
        sc.close();
    }
}