import java.util.*;
public class StudentBord{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String[] st=str.split(" ");
        int l=st.length;
        int[] board=new int[l];
        for(int i=0;i<l;i++){
            board[i]=Integer.parseInt(st[i]);
        }

        int len=board.length;
        int[] dummy=new int[len];
        int[] stud=new int[len];
        int[] raw=new int[len];
        int give=1;

        for(int i=0;i<len;i++){
            dummy[i]=give;
            stud[i]=give;
            raw[i]=give;
            give++;
        }
        int count=0;
        boolean bo=true;
        while(bo){
            count++;

            for(int i=0;i<len;i++){
                int b=board[i]-1;
                int s=raw[i];
                stud[b]=s;
            }
            if(Arrays.equals(stud,dummy)){
                System.out.println(count);
                bo=false;
                break;
            }
            for(int j=0;j<len;j++){
                raw[j]=stud[j];
            }
        }
    }
}