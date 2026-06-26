import java.util.*;
public class SecLargeSecSmall{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String[] s=str.split(",");
        int a[]=new int[s.length];

        for(int i=0;i<s.length;i++){
            a[i]=Integer.parseInt(s[i]);
        }
        int flarge=Integer.MIN_VALUE;
        int slarge=Integer.MIN_VALUE;
        int fsmall=Integer.MAX_VALUE;
        int ssmall=Integer.MAX_VALUE;

        for(int i=0;i<a.length;i++){
            
            if(a[i]>flarge){
                slarge=flarge;
                flarge=a[i]; 
            }
             else if (a[i] > slarge && a[i] != flarge) {
                slarge = a[i];
            }
        }
System.out.println("largest "+slarge+" "+flarge);

        for(int i=0;i<a.length;i++){
            if(a[i]<fsmall){
                ssmall=fsmall;
                fsmall=a[i];
            }
            else if(a[i]<ssmall && a[i]!=fsmall){
                ssmall=a[i];
            }
        }
System.out.println("smallest "+ssmall+" "+fsmall);

    }
}