import java.util.*;
public class CheckPalimdrone{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int len=str.length();
        int left=0;
        int right=len-1;

        while(left<=right){
            if(str.charAt(left)!=str.charAt(right)){
                System.out.println("it is not palimdrone");
                return;
            }
            left++;
            right--;
        }
        System.out.println("it is palimdrone");
    }
}