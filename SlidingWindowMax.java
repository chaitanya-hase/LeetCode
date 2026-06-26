import java.util.*;
public class SlidingWindowMax{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int k=Integer.parseInt(sc.nextLine());
        String[] str=sc.nextLine().split(" ");
        int len=str.length;
        int[] arr=new int[len];

        for(int i=0;i<len;i++){
            arr[i]=Integer.parseInt(str[i]);
        }
        ArrayList<Integer> list=new ArrayList<>();
        int max=Integer.MIN_VALUE;
        for(int i=0;i<len-k+1;i++){
            max = arr[i];
            for(int j = i; j < i + k; j++){
                max = Math.max(max, arr[j]);
            }
            list.add(max);
            
        }
        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i));
        }
    }
}