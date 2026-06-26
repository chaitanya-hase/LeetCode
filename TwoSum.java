import java.util.*;
public class TwoSum{
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int target=sc.nextInt();
        sc.nextLine();
        String str=sc.nextLine();
        HashMap<Integer,Integer> map=new HashMap<>();
        String[] s=str.split(" ");
        int len=s.length;
        for(int i=0;i<len;i++){
            map.put(Integer.parseInt(s[i]),i);
        }
        for(int i=0;i<len;i++){
            if(map.containsKey(target-Integer.parseInt(s[i]))){
                System.out.println(i+" "+map.get(target-Integer.parseInt(s[i])));
                break;
            }
        }
        
    }
}