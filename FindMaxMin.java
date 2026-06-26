import java.util.*;
public class FindMaxMin{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int l=sc.nextInt();
        int[] n=new int[l];
        for(int i=0;i<l;i++){
            n[i]=sc.nextInt(); 
        }
        int max=n[0];
        int min=n[0];

        for(int i=1;i<l;i++){
            max=Math.max(max,n[i]);
            min=Math.min(min,n[i]);
        }
        System.out.println(max+" "+min);
    }
}