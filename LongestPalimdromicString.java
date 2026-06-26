import java.io.*;
public class LongestPalimdromicString{
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String str=br.readLine();
        str=str.trim();
        int l=str.length();
        // System.out.println(str);
        int max=Integer.MIN_VALUE;
        // System.out.println(max);

        int start=0;
        int end=0;
        if(str==null || l<1) return;

        for(int i=0;i<l;i++){

            int len1=expand(str,i,i);
            int len2=expand(str,i,i+1);

            int len=Math.max(len1,len2);

            if(len>end-start){
                start=i-(len-1)/2;
                end=i+len/2;
            }
        }
        String result=str.substring(start,end+1);
        System.out.print(result+" "+result.length());
    }
    private static int expand(String s,int left,int right){
        while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
            left--;
            right++;
        }
        return right-left-1;
    }
}