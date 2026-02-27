import java.util.*;

public class DistinctNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> s = new ArrayList<>();
        ArrayList<String> l = new ArrayList<>();
        /*int n = sc.nextInt();
        for(int i =0;i<n;i++){
            String str =  sc.nextLine();
            s.add(str);
        }
        int m = sc.nextInt();
        for(int i =0;i<m;i++){
            String str =  sc.nextLine();
            l.add(str);
        }*/
        s.add("I Won Big Trophy");
        s.add("Lose Yourself win");
        l.add("win");
        l.add("lose");
        l.add("Sales");
        System.out.println(identifySpamApplications(s, l));
    }

    private static ArrayList<String> identifySpamApplications(ArrayList<String> applicantSubject, ArrayList<String> spamKeywords) {
        Set<String> hs = new HashSet<String>();
        ArrayList<String> res = new ArrayList<>();
        for(String spam: spamKeywords) {
            hs.add(spam.toLowerCase());
        }
        for(String s : applicantSubject){
            String st[] = s.split(" ");
            int count = 0;
            boolean flag = false;
            for(String word : st){
                if(hs.contains(word.toLowerCase())) {
                    count++;
                }
                if(count == 2) {
                    flag = true;
                    break;
                }
            }
            res.add(flag? "spam": "not_spam");
        }
        return res;
    }

}
