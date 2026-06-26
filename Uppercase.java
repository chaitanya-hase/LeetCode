import java.util.*;
public class Uppercase{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String[] s=str.toLowerCase().split(" ");
        // System.out.println(s[0]);
        StringBuilder sb=new StringBuilder();

        for(String p:s){
            if(p.length()==1){
                sb.append(Character.toUpperCase(p.charAt(0))).append(" ");
            }
            else{
                char first=Character.toUpperCase(p.charAt(0));
                char last=Character.toUpperCase(p.charAt(p.length()-1));
                String middle=p.substring(1,p.length()-1);

                sb.append(first).append(middle).append(last).append(" ");

            }
        }
        System.out.print(sb.toString());

    }
}