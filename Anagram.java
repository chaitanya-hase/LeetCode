import java.util.*;
public class Anagram{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String[] s=str.trim().toLowerCase().split(" ");
        
        if(s[0].length()!=s[1].length()){
            System.out.print("NOT ANAGRAM");
            return;
        }
        char[] c1=s[0].toCharArray();
        char[] c2=s[1].toCharArray();
        Arrays.sort(c1);
        Arrays.sort(c2);

        if(Arrays.equals(c1,c2)){
            System.out.println("It is Anagram");
        }
        else{
            System.out.print("It is not Anagram");
        }

    }
}