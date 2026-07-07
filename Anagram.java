import java.util.Scanner;
public class Anagram {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        int[] freq = new int[26];
        int[] freq2 = new int[26];
        boolean flag = true;
        for(int i=0;i<s1.length();i++){
            freq[s1.charAt(i)-'a']++;
            freq2[s2.charAt(i)-'a']++;
        }
        for(int i=0;i<26;i++){
            if(freq[i]!=freq2[i]){
                flag=false;
                break;
            }
        }
        if(flag){
            System.out.println("anagram");
        }
        else{
            System.out.println("not anagram");
        }
        sc.close();
    }
}
