
import java.util.Scanner;

public class Autobiographic{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int freq[]=new int[10];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'0']++;
        }
        for(int i=0;i<s.length();i++){
            int num=s.charAt(i)-'0';
            if(freq[i]!=num){
                System.out.println("Not autobiography");
                return;
            }
        }
        System.out.println("Autobiography");
    }
}