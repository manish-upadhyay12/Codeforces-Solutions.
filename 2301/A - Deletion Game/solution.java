import java.util.*;
 
public class Main {
 
    public static int check(int ar[]) {
 
        int count = 0;
 
        for (int i = ar.length - 1; i >= 1; i--) {
 
            int l = 0;
            int r = i - 1;
 
            while (l <= r) {
 
                int sum = ar[l] + ar[r];
 
                if (sum == ar[i]) {
                    count++;
                    break;
                }
                else if (sum < ar[i]) {
                    l++;
                }
                else {
                    r--;
                }
            }
        }
 
        return count;
    }
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        int t = sc.nextInt();
 
        while (t-- > 0) {
 
            int n = sc.nextInt();
 
            int ar[] = new int[n];
 
            for (int i = 0; i < n; i++) {
                ar[i] = sc.nextInt();
            }
 
            System.out.println(check(ar));
        }
 
        sc.close();
    }
}