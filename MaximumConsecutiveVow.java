
import java.util.Scanner;

public class MaximumConsecutiveVow {
    public static boolean isVowel(char ch){
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int k=sc.nextInt();
        int max=0;
        int vowel=0;
        for(int i=0;i<s.length();i++){
            if(isVowel(s.charAt(i))){
                vowel++;
            }
            if(i>=k){
                if(isVowel(s.charAt(i-k))){
                    vowel--;
                }
            }
            max=Math.max(max,vowel);
        }
        System.out.println(max);
    }
}
