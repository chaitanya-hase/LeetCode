import java.io.*;
public class KadansAlgo{
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String str=br.readLine();
        str=str.replace("[","").replace("]","");
        String[] s=str.split(" ");
        int len=s.length;
        int[] arr=new int[len];

        for(int i=0;i<len;i++){
            arr[i]=Integer.parseInt(s[i]);
        }

        int maxsum=arr[0];
        int r=arr[0];
        

        for(int i=1;i<len;i++){
            if(r<0){
                r=0;
            }

            r=Math.max(arr[i], r + arr[i]);
            maxsum=Math.max(maxsum,r);
        }
        System.out.println(maxsum);
    }
}