import java.io.*;
import java.util.*;

public class CCC23S2 {
    static final int MAX = 5008;
    static long[][] pre = new long[MAX][MAX];
  static class FastScanner {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");
        String next() {
            while(!st.hasMoreTokens())
                try {
                    st = new StringTokenizer(br.readLine());
                } catch (IOException e) {}
            return st.nextToken();
        }
 
        int nextInt() {
            return Integer.parseInt(next());
        }
 
        long nextLong() {
            return Long.parseLong(next());
        }
    }
  public static void main(String[] args) {
    FastScanner sc = new FastScanner();

        int n = sc.nextInt();
        int[] h = new int[MAX];
        for (int i = 1; i <= n; i++) {
            h[i] = sc.nextInt();
        }
        // calc for all of them
        for (int i = 1; i <= n; i++) {
            // window size i
            int l = 1, r = i;
            long best = Long.MAX_VALUE;
            while (r <= n) {
                pre[l][r] = Math.abs(h[l] - h[r]) + pre[l + 1][r - 1];
                best = Math.min(best, pre[l][r]);
                l++;
                r++;
            }
            System.out.print(best);
            if (i != n) System.out.print(" ");
        }
        System.out.println();

  }
}