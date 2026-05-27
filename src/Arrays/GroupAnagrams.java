package Arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {

    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String s : strs){
            int[] count = new int[26];
            for(char c : s.toCharArray()){
                count[c - 'a']++;
            }
            StringBuilder key = new StringBuilder();
            for(int c : count){
                key.append('#').append(c);
            }
            map.computeIfAbsent(key.toString(),k ->  new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }

     public static boolean isAnagram(String s, String t) {
         int[] count = new int[26];
         for (int i = 0; i < s.length(); i++) {
             count[s.charAt(i) - 'a']++;
             count[t.charAt(i) - 'a']--;
         }

         for (int i = 0; i < count.length; i++) {
             if(count[i]!=0){
                 return false;
             }
         }

         return true;
     }

    public static void main(String[] args) {
        System.out.println(GroupAnagrams.isAnagram("abc","bcd"));
        System.out.println(GroupAnagrams.groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}));
    }
}
