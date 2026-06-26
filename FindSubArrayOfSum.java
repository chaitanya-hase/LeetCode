import java.util.*;
public class FindSubArrayOfSum{
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String str=sc.nextLine();
    String[] s=str.split(" ");
    int len=s.length;
    int[] arr=new int[len];
    for(int i=0;i<len;i++){
        arr[i]=Integer.parseInt(s[i]);
    }
   int sum=0;
   HashMap<Integer,Integer>map=new HashMap<>();
   for(int i=0;i<len;i++){
    sum+=arr[i];
    if(sum==0){
        for(int j=0;j<=i;j++){
            System.out.print(arr[j]+" ");
            
        }
        break;
    }
   
    if(map.containsKey(sum)){
        int start=map.get(sum)+1;
        for(int j=start;j<=i;j++){
            System.out.print(arr[j]+" ");

        }
        break;
    }
     map.put(sum,i);
   }
}
}