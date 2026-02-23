import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;

public class CCC21S2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int M = Integer.parseInt(br.readLine()); // row
        int N = Integer.parseInt(br.readLine()); // col
        int K = Integer.parseInt(br.readLine());

        HashMap<String, Integer> row = new HashMap<>();
        HashMap<String, Integer> col = new HashMap<>();

        for(int i=0; i<K; i++){
            String[] A = br.readLine().split(" ");
            
            //try to remove the previous same action
            if(A[0].equals("R")){
                if(row.containsKey(A[1])) row.remove(A[1]);
                else row.put(A[1], 1);
            }else{
                if(col.containsKey(A[1])) col.remove(A[1]);
                else col.put(A[1], 1);
            }
        }

        int gold = 0;
        gold += row.size() * (N-col.size());
        gold += col.size() * (M-row.size());
        System.out.println(gold);
    }
}