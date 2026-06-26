import java.io.*;
public class HappySad{
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int N=Integer.parseInt(br.readLine());
        double happy=N;
        double sad=0;

        for(int i=0;i<4;i++){
            double newhappy=(0.3*happy+sad*0.5);
            double newsad=(0.5*sad+0.7*happy);
            happy=(double)newhappy;
            sad=(double)newsad;
        }
        System.out.println(happy);
        System.out.println(sad);
    }
}