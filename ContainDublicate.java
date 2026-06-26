import java.util.*;
public class ContainDublicate{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String[] s=str.split(" ");
        int len=s.length;
        int[] arr=new int[len];
        for(int i=0;i<len;i++){
            arr[i]=Integer.parseInt(s[i]);

        }
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<len;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        for(int key:map.keySet()){
            if(map.get(key)>=2){
                System.out.print(key+" ");
            }
        }
    }
}