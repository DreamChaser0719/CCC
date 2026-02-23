import java.util.Arrays;
import java.util.Scanner;
public class CCC18S1 {
 
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int N11 = sc.nextInt();
    double []V = new double[N11];
    double minimum = Double.MAX_VALUE;
 
    for (int i = 0; i<N11; i++) {
      V[i] = sc.nextDouble();
    }
 
    Arrays.sort(V);
 
    for (int i = 1; i<N11-1; i++) {
        double total1 = (V[i+1]-V[i-1])/2;
 
        if (total1<minimum) {
          minimum = total1;
        }
    }
 
    System.out.printf("%.1f",minimum);    //only 1 decimal
 
    sc.close();
  }
 
 
}