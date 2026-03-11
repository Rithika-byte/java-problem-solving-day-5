
import java.util.*;
public class Q2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s1=sc.next();
        String s2=sc.next();
        List<Character> list1=new ArrayList<>();
        List<Character> list2=new ArrayList<>();
        for(int i=0;i<s1.length();i++){
            if(!list1.contains(s1.charAt(i))){
                list1.add(s1.charAt(i));
            }
        }
        for(int i=0;i<s2.length();i++){
            if(!list2.contains(s2.charAt(i))){
                list2.add(s2.charAt(i));
            }
        }
        if(list1.size()==list2.size()){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
    }
}
