
import java.util.Scanner;

public class Line_Trip {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);
        int t = ob.nextInt();
        while (t-- > 0) {
            int n = ob.nextInt();
            int x = ob.nextInt();
            int[] arr = new int[n];
            for (int i=0;i < n;i++) {
                arr[i]=ob.nextInt();
            }
            int maxdiff = arr[0];
            for (int i = 1; i < n; i++) {
                maxdiff = Math.max(maxdiff, arr[i] - arr[i - 1]);
            }
            maxdiff = Math.max(maxdiff, 2 * (x - arr[n - 1]));
            System.out.println(maxdiff);
        }
    }
}

