import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
 
public class CCC16S2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
 
        int type = Integer.parseInt(br.readLine());
        int N = Integer.parseInt(br.readLine());
        int[] D = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        int[] P = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        Arrays.sort(D);
        Arrays.sort(P);
 
        int total = 0;
 
        if(type==1){
            for(int i=0; i<N; i++){
                total+=Math.max(D[i], P[i]);
            }
        }else{
            for(int i=0; i<N; i++){
                total+=Math.max(D[N-i-1], P[i]);
            }
        }
 
        System.out.println(total);
    }
}