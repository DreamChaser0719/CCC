import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
 
public class CCC17S1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
 
        int N = Integer.parseInt(br.readLine());
 
        String[] A = br.readLine().split(" ");
        String[] B = br.readLine().split(" ");
 
        int[] asum = new int[N+1];
        int[] bsum = new int[N+1];
        asum[0]=0;
        bsum[0]=0;
 
        for(int i=0; i<N; i++){
            asum[i+1]=asum[i]+Integer.parseInt(A[i]);
            bsum[i+1]=bsum[i]+Integer.parseInt(B[i]);
        }
 
        int idx=0;
 
        for(int i=1; i<N+1; i++){
            if(asum[i]==bsum[i]){
                idx=i;
            }
        }
 
        System.out.println(idx);
    }
}