import java.io.*;
public class IPAddress{
    public static void main(String[] Args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String str=br.readLine();

        String[] parts=str.split("\\.");
        // System.out.println(parts[0]);123.45.56.70
        if(parts.length!=4){
            System.out.println("Invalid");
            return ;
        }
        
        for(String p:parts){
            if(p.length()==0){
                System.out.println("Invalid");
                return;
            }
            if(p.length()>1 && p.charAt(0)=='0'){
                System.out.println("Invalid");
                return;
            }
            for(int c:p.toCharArray()){
                if(!Character.isDigit(c)){
                    System.out.println("Invalid");
                    return;
                }

            }
            int n=Integer.parseInt(p);
            if(n<0 || n>255){
                System.out.println("Invalid");
            }

        }
        System.out.println("Valid IP");
        
       
    }
}