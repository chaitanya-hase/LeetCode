import java.io.*;
public class Pangram{
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String str=br.readLine();
        boolean[] arr=new boolean[26];
        str=str.toLowerCase();
        for(int i=0;i<str.length();i++){
            char c=str.charAt(i);
            if(c>='a' && c<='z'){
                arr[c-'a']=true;
            }
        }
        for(boolean b:arr){
            if(!b){
                System.out.println("NOT Pangram");
                return;
            }
        }
        System.out.println("It is pangram");
    }
}