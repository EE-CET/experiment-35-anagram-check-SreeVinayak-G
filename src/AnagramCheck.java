import java.util.*;
public class AnagramCheck {
        private static boolean isAnagram(String s1,String s2,int[] char1){
                s1 = s1.toLowerCase();
                s2 = s2.toLowerCase();
                Arrays.fill(char1,0);
                for(int i=0;i<s1.length();i++){
                        char1[s1.charAt(i)-'a']++;
                }
                for(int i=0;i<s2.length();i++){
                        char1[s2.charAt(i)-'a']--;
                }
                for(int i=0;i<26;i++){
                        if(char1[i]!=0){
                                return false;
                        }
                }
                return true;
        }
        public static void main(String[] args){
                Scanner sc = new Scanner(System.in);
                String str1 = sc.nextLine();
                String str2 = sc.nextLine();
                int[] char1 = new int[26];
                boolean flag = isAnagram(str1, str2, char1);
                System.out.println(flag);
        }
}
