import java.util.*;
public class PerfectSqaure{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int sqrt=(int)Math.sqrt(num);
        if(sqrt*sqrt==num){
            System.out.print("Number is perfect sqaure number ");

        }
        else{
            System.out.print("number is not perfect number");
        }


    }
}