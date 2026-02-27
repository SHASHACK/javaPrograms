package coding;

public class RemovePart {
    public static void main(String[] args) {
        String s = "daabcbaabcbc";
        String part = "abc";
        System.out.println(removeOccurrences(s,part));
    }
    public static String removeOccurrences(String s, String part) {
        int len = part.length();
        while(s.contains(part)){
            int ind = s.indexOf(part);
            s = s.substring(0,ind) + s.substring(ind+len);
            System.out.println(s);
        }
        return s;
    }
}
