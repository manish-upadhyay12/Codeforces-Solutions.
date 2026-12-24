import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        int a = sc.nextInt();
        int b = sc.nextInt();
 
        int diff = 0;
        int same = 0;
 
        int min = Math.min(a, b);
        int max = Math.max(a, b);
 
        diff = min;
 
        same = (max - min) / 2;
 
        System.out.println(diff + " " + same);
    }
}