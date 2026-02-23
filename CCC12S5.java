import java.util.*;
 
public class CCC12S5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] dp = new int[r+5][c+5];
        boolean[][] cat = new boolean[r+5][c+5];
 
        int k = sc.nextInt();
 
        for(int i = 1; i <= k; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            cat[x][y] = true;
        }
 
        dp[1][1] = 1;

 
        for(int i = 1; i <= r; i++) {
            for(int j = 1; j <= c; j++) {
                if(i==1 && j==1) continue;
                
                if(cat[i][j]) continue;
                
                dp[i][j] = dp[i-1][j] + dp[i][j-1];
            }
        }
 
        System.out.println(dp[r][c]);
        sc.close();
    }
}