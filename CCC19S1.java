import java.io.*;
 
public class CCC19S1 {
 
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
 
    int[][] arr = new int[2][2];
    arr[0][0] = 1;
    arr[0][1] = 2;
    arr[1][0] = 3;
    arr[1][1] = 4;
 
    String N = br.readLine();
    int temp = 0;
 
    int countH = 0;
    for (int i = 0; i < N.length(); i++)
    {
        if (N.charAt(i)=='H') {
          countH++;
        }
 
    }
 
 
    int countV = N.length()-countH;
      if (countV%2==1)
      {
        temp = arr[0][0];
        arr[0][0] = arr[0][1];
        arr[0][1] = temp;
        temp = arr[1][0];
        arr[1][0] = arr[1][1];
        arr[1][1] = temp;
      }
 
      if (countH%2==1)
      {
        temp = arr[0][0];
        arr[0][0] = arr[1][0];
        arr[1][0] = temp;
        temp = arr[0][1];
        arr[0][1] = arr[1][1];
        arr[1][1] = temp;
      }
 
 
    System.out.println(arr[0][0] + " " + arr[0][1]);
    System.out.println(arr[1][0] + " " + arr[1][1]);
 
 
 
  }
 
}