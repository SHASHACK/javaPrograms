package leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class MergeOverlapping {
    public static void main(String[] args) {
        int [][] arr  ={{1,4},{0,4}};
        int res[][] = mergeArr(arr);
        for(int i =0;i< res.length;i++){
            System.out.println(res[i][0] +" " +res[i][1]);

        }
    }

    private static int[][] mergeArr(int[][] arr) {
        ArrayList<Pair> al = new ArrayList<>();
        ArrayList<Pair> res = new ArrayList<>();
        for(int i = 0;i<arr.length;i++){
            Pair p = new Pair(arr[i][0], arr[i][1]);
            al.add(p);
        }
        Collections.sort(al);
        int len = al.size();
        int ini = al.get(0).i;
        int fin = al.get(0).j;
        for(int i = 1;i<len;i++) {
            if(al.get(i).i <= fin) {
                fin = al.get(i).j;
            } else {
                Pair p = new Pair(ini, fin);
                res.add(p);
                ini = al.get(i).i;
                fin = al.get(i).j;
            }
        }
        if(ini != 0){

        }
        int resArr[][] = new int[res.size()][2];
        int i = 0;
        for(Pair p : res) {
            resArr[i][0] = p.i;
            resArr[i][1] = p.j;
            i++;
        }
        return resArr;
    }
    public static class Pair implements Comparable<Pair> {
        int i;
        int j;

        Pair(int i, int j){
            this.i = i;
            this.j = j;
        }

        @Override
        public int compareTo(Pair obj) {
            return this.i - obj.i;
        }
    }
}
