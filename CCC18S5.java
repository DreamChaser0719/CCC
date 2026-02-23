import java.io.*;
import java.util.*;
 
 
public class CCC18S5 { 

  public static class edge implements Comparable<edge>{
    int bv;
    int ev;
    long cost;
    boolean portal; //if true then portal if not true then flight

    public edge(int b, int e, long c, boolean p){
      bv=b;
      ev=e;
      cost=c;
      portal=p;
    }
	  public int compareTo(edge o) {
		  return Long.compare(this.cost, o.cost);
	  }
  }

  public static int parentC[];
  public static int parentP[];

  public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
 
      String A[] = br.readLine().split(" ");
      int N = Integer.parseInt(A[0]);
      int M = Integer.parseInt(A[1]);
      int P = Integer.parseInt(A[2]);
      int Q = Integer.parseInt(A[3]);

      edge map[] = new edge[(P+Q)];

      for(int i = 0; i<P; i++){ //flights input
        A = br.readLine().split(" ");
        int bv = Integer.parseInt(A[0]);
        int ev = Integer.parseInt(A[1]);
        long cost = Integer.parseInt(A[2]);
        map[i]=new edge(bv,ev,cost,false);
      }

      for(int i = P; i<Q+P; i++){ //portals input
        A = br.readLine().split(" ");
        int bv = Integer.parseInt(A[0]);
        int ev = Integer.parseInt(A[1]);
        long cost = Integer.parseInt(A[2]);
        map[i]=new edge(bv,ev,cost,true);
      }

      Arrays.sort(map);
      parentC = new int[M+1];
      parentP = new int[N+1];

      Arrays.fill(parentC, -1);
      Arrays.fill(parentP, -1);

      int totC = M; //total number of groups of cities (disjoint set union)
      int totP = N; //total number of groups of planets (disjoint set union)

      long mstcost = 0;

      long ogcost = 0; //sum cost of every single flight and portal

      for(int i = 0; i<P+Q; i++){
        int bv = map[i].bv;
        int ev = map[i].ev;

       

        long cost = map[i].cost;
        boolean portal = map[i].portal;

        

        if(portal==true){
          ogcost = ogcost+cost*M;
          int bvroot = find(bv, true); //leader node for group of planets that planet bv is in
          int evroot = find(ev, true);
          if(bvroot!=evroot){
            parentP[bvroot]=evroot;
            mstcost = mstcost + cost*totC;
            totP--; //subtract one in the total number of planet groups
          }
        }else{
          ogcost = ogcost+cost*N;
          int bvroot = find(bv, false); //leader node for group of cities that city bv is in
          int evroot = find(ev, false);
          if(bvroot!=evroot){
            parentC[bvroot]=evroot;
            mstcost = mstcost + cost*totP;
            totC--; //subtract one in the total number of city groups
          }
        }
      }
      System.out.println(ogcost-mstcost);


      
  }

  public static int find(int n, boolean portal){
    if(portal==true){ //if we are merging planets with portals
      if(parentP[n]==-1) return n;
      return parentP[n]=find(parentP[n], portal);
    }else{ //if we are merging cities with flights
      if(parentC[n]==-1) return n;
      return parentC[n]=find(parentC[n], portal);
    }
  }
 
 
}