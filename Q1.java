import java.util.HashSet;
import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int k = sc.nextInt();
        int maxLength = 0;
        for(int i = 0; i < s.length(); i++) {
            HashSet<Character> set = new HashSet<>();
            for(int j = i; j < s.length(); j++) {
                set.add(s.charAt(j));
                if(set.size() > k) {
                    break;
                }
                maxLength = Math.max(maxLength, j - i + 1);
            }
        }
        System.out.println(maxLength);
    
    }
}