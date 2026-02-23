import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
 
public class CCC21S1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
 
        int N = Integer.parseInt(br.readLine());
        String[] A = br.readLine().split(" ");
        String[] B = br.readLine().split(" ");
 
        Double area = 0d;
 
        for(int i=0; i<A.length-1; i++){
            int l = Integer.parseInt(A[i]);
            int r = Integer.parseInt(A[i+1]);
            int w = Integer.parseInt(B[i]);
 
            double h = (l+r)/2d;
            area+=h*w;
        }
 
        System.out.println(area);
    }
}