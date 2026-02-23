import java.util.*;

public class CCC23S1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

int N = sc.nextInt();
int a [][] = new int [2][N];
int count = 0;

for (int i = 0; i < 2; i++) {
  for (int h = 0; h < N; h++) {
    a[i][h] = sc.nextInt();
    if (a[i][h] == 1) {
      count += 3;
    }
  }
}

for (int i = 0; i < N-1; i++) {
      if (a[0][i] == 1 && a[0][i+1] == 1) {
        count -= 2;
      } if (a[1][i] == 1 && a[1][i+1] == 1) {
        count -= 2;
      }
}
for (int i = 0; i < N; i++) {
 if (a[0][i] == 1 && a[1][i] == 1 && i % 2 == 0) {
      count -= 2;
    }
}
sc.close();
System.out.println(count);
  }
}