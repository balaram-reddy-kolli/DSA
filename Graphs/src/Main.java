import java.util.*;
class Pair{
    int n,d;
    Pair(int n,int d){
        this.n=n;
        this.d=d;
    }
}
public class Main {
    public static void main(String[] args) {
        int[][] a= {{1,2,2}, {2,5,5},{2,3,4}, {1,4,1},{4,3,3},{3,5,1}};
        System.out.println(sp(5,6,a));
    }
    public static List<Integer> sp(int n, int m, int edges[][]){
        //  Code Here.
        List<List<Pair>> adj = new ArrayList<>();
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<m;i++){
            adj.get(edges[i][0]).add(new Pair(edges[i][1],edges[i][2]));
            adj.get(edges[i][1]).add(new Pair(edges[i][0],edges[i][2]));
        }
        int[] parent=new int[n+1];
        int[] dist=new int[n+1];
        for(int i=1;i<=n;i++){
            dist[i]=(int)1e9;
            parent[i]=1;
        }
        dist[1]=0;
        PriorityQueue<Pair> q = new PriorityQueue<Pair>((a,b)-> a.d-b.d);
        q.add(new Pair(1,0));
        while(q.size()!=0){
            int di=q.peek().d;
            int node=q.peek().n;
            q.remove();
            for(Pair p : adj.get(node)){
                int adjnode = p.n;
                int ed=p.d;
                if(di+ed<dist[adjnode]){
                    dist[adjnode]=di+ed;
                    q.add(new Pair(adjnode,dist[adjnode]));

                    parent[adjnode]=node;
                }
            }
        }
        List<Integer> l = new ArrayList<>();
        if(dist[n]==(int)1e9){
            l.add(-1);
            return l;
        }
        int node=n;
        while(parent[node]!=node){
            l.add(node);
            node=parent[node];
        }
        l.add(node);
        l.add(dist[n]);
        Collections.reverse(l);
        return l;




    }
}