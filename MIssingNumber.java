import java.io.*;
import java.util.*;

public class MissingNumber{
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String[] arr=br.readLine().split(" ");
        
        int sum=0;
        int len=arr.length;
        int[] arr1=new int[len];
        for(int i=0;i<len;i++){
             arr1[i]=Integer.parseInt(arr[i]);
        }
        int l=len+1;
        int total=l*(l+1)/2;
        for(int i=0;i<len;i++){
            sum=sum+arr1[i];
        }
        System.out.print(total-sum);
    }
}