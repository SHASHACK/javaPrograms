package coding;

import java.util.*;

public class ReorderingRoutes {
    static int step =0;
    public static void main(String[] args) {
        int conn[][] = {{0,1},{1,3},{2,3},{4,0},{4,5}};
        int len = conn.length;
        System.out.println(minReorder(len, conn));
    }
    public static int minReorder(int n, int[][] connections) {
        HashMap<Integer,List<Integer>> hm = new HashMap<>();
        Set<String> connectedSets = new HashSet<>();
        for(int obj[] : connections) {
            List<Integer> currNodes =hm.getOrDefault(obj[0], new ArrayList<>());
            currNodes.add(obj[1]);
            hm.put(obj[0], currNodes);

            currNodes =hm.getOrDefault(obj[1], new ArrayList<>());
            currNodes.add(obj[0]);
            hm.put(obj[1], currNodes);

            connectedSets.add(obj[0]+","+obj[1]);
        }
        return alignedNodes(hm, connectedSets, 0, -1);
    }

    private static int alignedNodes(HashMap<Integer, List<Integer>> hm, Set<String> connectedSets, int curr, int parent) {
        int count =0;
        for(int obj : hm.get(curr)){
            if(obj == parent) continue;
            String node = curr+","+obj;
            if(connectedSets.contains(node)) count++;
            count += alignedNodes(hm,connectedSets,obj, curr);
        }
        return count;
    }
}
