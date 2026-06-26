import java.util.*;
public class SumSubset{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String[] s=str.split(" ");
        int target=sc.nextInt();
        int len=s.length;
        int[] arr=new int[len];
        boolean found=false;
        for(int i=0;i<len;i++){
            arr[i]=Integer.parseInt(s[i]);
        }
        
        for(int i=0;i<(1<<len);i++){
            int sum=0;
            ArrayList<Integer> l=new ArrayList<>();
            for(int j=0;j<len;j++){
                if((i & (1<<j))!=0){
                    sum=sum+arr[j];
                    l.add(arr[j]);
                }
            }
             if (sum == target) {
                found = true;
                System.out.println("Subset found: " + l);
            }
        }
         if (!found) {
            System.out.println("No subset found");
        }

    }
}