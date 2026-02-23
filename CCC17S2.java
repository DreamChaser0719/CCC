import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.stream.Stream;
 
public class CCC17S2 {
  public static void main(String[] args) throws NumberFormatException, IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int N = Integer.parseInt(br.readLine());
    int[] observations = Stream.of(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
 
    Arrays.sort(observations);
 
    int[] real_observations = new int[N];
 
    int i2 = Math.round(N/2) - ((N % 2 == 0) ? 1 : 0);
    for(int i = 0; i < N; i+=2) {
      real_observations[i] = observations[i2];
      i2--;
    }
 
    i2 = Math.round(N/2) +  ((N % 2 == 0) ? 0 : 1);
    for(int i = 1; i < N; i+=2) {
      real_observations[i] = observations[i2];
      i2++;
    }
 
    for(int i:real_observations)System.out.print(i + " ");
  }
}