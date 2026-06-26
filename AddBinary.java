import java.util.*;
public class AddBinary{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String b1=sc.nextLine();
        String b2=sc.nextLine();

        int i=b1.length()-1;
        int j=b2.length()-1;
        int carry=0;

        StringBuilder sb=new StringBuilder();
        while(i>=0 || j>=0 || carry==1){
           int sum=carry;
           if(i>=0){
            sum=sum+(b1.charAt(i)-'0');
            i--;
           }
           if(j>=0){
            sum=sum+(b2.charAt(j)-'0');
            j--;
           }
           sb.append(sum%2);
           carry=sum/2;

        }
        System.out.println(sb.reverse().toString());

    }
}