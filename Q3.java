import java.util.*;

public class Q3{
    public static void main(String[] args) {
        String[] words = {"eat","tea","tan","ate","nat","bat"};
        HashMap<String, ArrayList<String>> map = new HashMap<>();
        for(String word : words){
            char arr[] = word.toCharArray();
            Arrays.sort(arr);
            String sorted = new String(arr);
            if(!map.containsKey(sorted)){
                map.put(sorted, new ArrayList<>());
            }
            map.get(sorted).add(word);
        }
        System.out.println(map.values());
    }
}