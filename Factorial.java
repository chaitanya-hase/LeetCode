import java.util.*;
public class Factorial{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
    
        System.out.println(fact(n));
    }

       public static int fact(int i){
            if(i==1 || i==0){
                return 1;
            }
            else{
                return i*fact(i-1);
            }
        }
}