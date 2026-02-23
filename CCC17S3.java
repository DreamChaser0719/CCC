import java.io.*;
import java.util.*;

public class CCC17S3 {
    static StringTokenizer st;
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static int N, fence_length, height_cnt;
    static int[] woods = new int[2001], res_length = new int[4001];
    public static void main(String[] args) throws IOException{
        N = Integer.parseInt(br.readLine());
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            woods[Integer.parseInt(st.nextToken())] += 1;
        }
        cnt();
        search();
        System.out.println(fence_length + " " + height_cnt);
    }
    static void cnt(){
        for (int i = 1; i <= 2000; i++) {
            if (woods[i]!=0){
                if (woods[i]>1){
                    res_length[i*2]+=woods[i]/2;
                }
                for (int j = i+1; j <= 2000; j++) {
                    if (woods[j]!=0) res_length[i+j] += Math.min(woods[i], woods[j]);
                }
            }
        }
    }
    static void search(){
        fence_length = 1; height_cnt = 0;
        for (int i = 1; i <= 4000; i++) {
            if (res_length[i]>fence_length){
                fence_length = res_length[i];
                height_cnt = 1;
            }
            else if (res_length[i] == fence_length){
                height_cnt+=1;
            }
        }
    }
}