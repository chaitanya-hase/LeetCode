import java.util.*;
public class ContainerWithMostWater{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String[] s=str.split(" ");
        int len=s.length;
        int[] arr=new int[len];
        for(int i=0;i<len;i++){
            arr[i]=Integer.parseInt(s[i]);
        }
        int left=0;
        int right=len-1;

        int area=(right-left)*Math.min(arr[left],arr[right]);
        int maxWater=area;
        while(left<right){
        area=(right-left)*Math.min(arr[left],arr[right]);
        maxWater=Math.max(area,maxWater);
        if(arr[left]<arr[right]){
            left++;
        }
        else{
            right--;
        }
        }
        System.out.println("Most water containing container is "+maxWater);
    }
    

}