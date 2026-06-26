import java.util.*;
public class Armstrong{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int count=0;
        while(temp>0){
            temp=(int)temp/10;
            count++;
        }int ans=0;
        temp=n;
        while(temp>0){
            int p=1;
            int pow=temp%10;
            temp=(int)temp/10;
            for(int i=0;i<count;i++){
                p=p*pow;
            }
            ans=ans+p;
        }
        if(n==ans){
            System.out.print("It is armstrong number");
        }
        else{
            System.out.print("It is not armstrong number");
        }
    }
}