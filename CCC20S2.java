import java.util.*;

public class CCC20S2 {
  public static void main(String[] args) {

   Scanner sc = new Scanner(System.in);
   int M=sc.nextInt();
   int N=sc.nextInt();  
   int[][] A=new int[M+1][N+1];
   //input M*N numbers and save into 2D integer array
   for(int r=1; r<=M; r++) {
      for(int c=1; c<=N; c++) {
        A[r][c]=sc.nextInt();
      }
   }

   int[][] step = new int[M+1][N+1];
   for (int r = 0; r <= M; r++) {
      Arrays.fill(step[r], Integer.MAX_VALUE);
   }
   step[1][1] = 0;

   LinkedList<Integer> rQ = new LinkedList<Integer>();
   LinkedList<Integer> cQ = new LinkedList<Integer>();

   rQ.add(1);
   cQ.add(1);

    boolean[] visited = new boolean[1000001];
    while (!rQ.isEmpty()) {
      int r = rQ.poll();
      int c = cQ.poll();
      int val = A[r][c];
      if (!visited[val]) {
          visited[val] = true;
          for (int i=1;i<=(int)Math.sqrt(val);i++) {
            
            if (val%i != 0 ) {
              continue;
            }
            int r1 = i;
            int c1 = val/i;
            if (r1<= M && c1 <= N && step[r1][c1] > step[r][c]+1) {
              step[r1][c1] = step[r][c]+1;
              rQ.add(r1);
              cQ.add(c1);
            }
            
            int r2 = val/i;
            int c2 = i;
            if (r2<= M && c2 <= N && step[r2][c2] > step[r][c]+1) {
              step[r2][c2] = step[r][c]+1;
              rQ.add(r2);
              cQ.add(c2);
            }
          }
      }
    }

    if (step[M][N] == Integer.MAX_VALUE) {
        System.out.println("no");
    } else {
        System.out.println("yes");
    }
    sc.close();
  }
}