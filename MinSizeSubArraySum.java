import java.io.*;
public class MinSizeSubArraySum{
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String str=br.readLine();
        int target=Integer.parseInt(br.readLine());
        str=str.replace("(","").replace(")","");
        
        String[] s=str.split(" ");
        int len=s.length;
        int[] arr=new int[len];
        // System.out.println(len+" "+s[0]);
        for(int i=0;i<len;i++){
            arr[i]=Integer.parseInt(s[i]);
        }
        int left=0;
       
        int min=Integer.MAX_VALUE;
        int sum=0;
        for(int right=0;right<arr.length;right++){
            sum+=arr[right];
            while(sum>=target){
                min=Math.min(min,right-left+1);
                sum-=arr[left];
                left++;
            }
        }
        System.out.print(min==Integer.MAX_VALUE?0:min);

       


    }
}