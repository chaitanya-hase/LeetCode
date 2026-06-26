import java.io.*;
public class LaptopCharge{
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int charge=Integer.parseInt(br.readLine());
        String[] str=br.readLine().split(" ");
        int len=str.length;
        int[] arr=new int[len];

        for(int i=0;i<len;i++){
            arr[i]=Integer.parseInt(str[i]);
        }
        int count=0;
        for(int i=0;i<len;i++){
            if(arr[i]>=charge){
                // if(count==0){
                //     System.out.print(arr[i]);
                //     count++;
                // }
                // else{
                //     System.out.print(" "+arr[i]);
                //     count++;

                // }
                count++;

            }
        }
         System.out.print(count);

    }
}