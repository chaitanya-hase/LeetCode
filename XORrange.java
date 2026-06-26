import java.io.*;
class XORrange{
    public static int XORupto(int n){
        if(n%4==0) return n;
        if(n%4==1) return 1;
        if(n%4==2) return n+1;
        return 0;
    }

    public static int XOR(int l,int r){
        return XORupto(r)^XORupto(l-1);
    }


    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int l=Integer.parseInt(br.readLine());
        int r=Integer.parseInt(br.readLine());

        System.out.print(XOR(l,r));


    }
}