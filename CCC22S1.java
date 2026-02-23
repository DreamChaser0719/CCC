import java.util.Scanner;

public class CCC22S1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int N = sc.nextInt();
    int ans = 0;

    for(int i = 0; i <= N/4; i++) {
      if( (N - 4*i) % 5 == 0 ) ans++;
    }
    
    System.out.println(ans);
    
    sc.close();
  }
}