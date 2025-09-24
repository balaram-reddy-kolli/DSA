import java.util.*;
public class Graph1 {
    static class Edge{
        int s,d,w;
        public Edge(int s,int d,int w){
            this.s=s;
            this.d=d;
            this.w=w;
        }
    }
    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<Edge>();
        }
        /*


        */
        graph[0].add(new Edge(0,1,1));
        graph[0].add(new Edge(0,2,4));
        graph[1].add(new Edge(1,0,1));
        graph[1].add(new Edge(1,3,2));
        graph[2].add(new Edge(2,0,4));
        graph[2].add(new Edge(2,3,3));
        graph[3].add(new Edge(3,1,2));
        graph[3].add(new Edge(3,2,3));

    }
    public static void bfs(ArrayList<Edge> graph[] ,int v){
        boolean[] visit=new boolean[v];
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        while(!q.isEmpty()){
            int a=q.remove();
            if(!visit[a]) {
                System.out.print(a + " ");
                visit[a] = true;

                for (int i = 0; i < graph[a].size(); i++) {
                    Edge e = graph[a].get(i);
                    q.add(e.d);
                }
            }
        }
        System.out.println();
    }
    public static void dfs(ArrayList<Edge> graph[],int v){
        boolean[] visit = new boolean[v];
        Stack<Integer> s = new Stack<>();
        s.add(0);
        while(!s.isEmpty()){
            int cur=s.pop();
            if(!visit[cur]){
                System.out.print(cur+" ");
                visit[cur]=true;

                for(int i=0;i<graph[cur].size();i++){
                    Edge e=graph[cur].get(i);
                    s.push(e.d);
                }
            }
        }
        System.out.println();
    }
    public static void printAllP(ArrayList<Edge> graph[],int s,int d,String p,boolean[] visit){
        if(s==d){
            System.out.println(p);
            return;
        }
        for(int i=0;i<graph[s].size();i++){
            Edge e=graph[s].get(i);
            if(!visit[e.d]){
                visit[e.d]=true;
                printAllP(graph,e.d,d,p+"->"+e.d,visit);
                visit[e.d]=false;
            }
        }
    }
    public static void main(String[] args) {
        int v=4;
        ArrayList<Edge> graph[] = new ArrayList[v];
        createGraph(graph);
        /*bfs(graph,v);
        dfs(graph,v);*/
        boolean[] b=new boolean[v];
        b[0]=true;
        printAllP(graph,0,3,""+0,b);
    }
}
