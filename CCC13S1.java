import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CCC13S1 {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    public static void main(String[] args) throws IOException{
        int N = Integer.parseInt(br.readLine());
        while (true){
            N++;
            int [] count = new int[10];
            boolean isAns = true;
            String s = String.valueOf(N);
            for (int i = 0; i < s.length(); i++) {
                count[Integer.parseInt(String.valueOf(s.charAt(i)))] += 1;
            }
            for (int nxt : count) {
                if (!(nxt==1 || nxt == 0)) {
                    isAns = false;
                    break;
                }
            }
            if (isAns) {
                System.out.println(s);
                return;
            }
        }
    }
}