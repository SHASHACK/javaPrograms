package leetcode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class CourseScheduleII {
    public static void main(String[] args) {
        int numCourses = 4;
        int[][] prerequisites = {{1,0},{2,0},{3,1},{3,2}};
        int [] res = findOrder(numCourses, prerequisites);
        for(int i : res) {
            System.out.print(i + " ");
        }
    }

    public static int[] findOrder(int numCourses, int[][] prerequisites) {
        HashMap<Integer,Integer> hm =new HashMap<>();
        int visited[] = new int[ numCourses];
        for(int i =0;i<prerequisites.length;i++){
            hm.put(prerequisites[i][0],prerequisites[i][1]);
        }
        int currNode = numCourses-1;
        boolean flag = false;
        ArrayList<Integer> al = new ArrayList<>();
        al.add(currNode);
        while(visited[currNode] == 0 && hm.containsKey(currNode)){
            visited[currNode] = 1;
            int node = hm.get(currNode);
            if(visited[node] == 1){
                flag = true;
                break;
            }
            else {
                al.add(node);
                currNode = node;
            }
        }
        if(flag) return (new int[0]);

        int res [] = new int[al.size()];
        int k = 0;
        for(int i = al.size()-1;i>=0;i--){
            res[k++] = al.get(i);
        }
        return res;
    }
}
