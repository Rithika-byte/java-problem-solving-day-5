import java.util.Scanner;

public class GoodorBad{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        if(isGood(str)){
            System.out.println("Good");
        }
        else{
            System.out.println("Bad");
        }
    }
    public static boolean isGood(String str){
        int vowel=0;
        int consonant=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(isVowel(ch)){
                vowel++;
                consonant=0;
            }
            else if(ch=='?'){
                vowel++;
                consonant++;
            }
            else{
                consonant++;
                vowel=0;
            }

            if(vowel>=3 || consonant>=5){
                return false;
            }
        }
        return true;
    }
    public static boolean isVowel(char ch){
        if(ch=='a'|| ch=='e'||ch=='i'||ch=='o'||ch=='u'){
            return true;
        }
        return false;
    }
}