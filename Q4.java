
import java.util.Scanner;

public class Q4{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String[] parts=s.split(" ");
        for(int i=parts.length-1;i>=0;i--){
            System.out.print(parts[i]+" ");
        }
    }
}