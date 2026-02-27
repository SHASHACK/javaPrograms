package coding;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class HCLTech {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();
        HashMap<Integer, List<String>> hm = new HashMap<>();
        for(int i =0;i<=n;i++){
            String str = sc.nextLine();
            List<String> ls = hm.getOrDefault(str.length(), new ArrayList<>());
            ls.add(str);
            hm.put(str.length(), ls);
        }
        System.out.println(hm);
    }
}
