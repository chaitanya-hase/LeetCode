import java.io.*;
public class LookAndSay{
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        if(n<=0) {
            System.out.println("invalid number");
        }

        String res="1";
        
        for(int i=1;i<n;i++){
            StringBuilder sb=new StringBuilder();
            char[] chars=res.toCharArray();
            
            for(int j=0;j<chars.length;j++){
                int count=1;

                while(j+1<chars.length && chars[j]==chars[j+1]){
                    count++;
                    j++;
                }
                sb.append(count).append(chars[j]);  
            }
            res=sb.toString();

        }
        System.out.println(res);
    }
}