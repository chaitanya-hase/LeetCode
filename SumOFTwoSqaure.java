import java.io.*;
public class SumOfTwoSqaure{
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        int left=0;
        int right=(int)Math.sqrt(n);
        int sum=0;
        while(left<=right){
            sum=left*left+right*right;
            if(sum==n){
                System.out.println("Yes it is sum of two sqaure");
                return;
            }
            else if(sum<n){
                left++;
            }
            else{
                right--;
            }
        }
        System.out.println("no, it is not sum of two sqaure");
    }
}