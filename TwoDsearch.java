import java.util.*;
public class TwoDsearch{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        sc.nextLine();
        int n=sc.nextInt();
        sc.nextLine();
        int[][] arr=new int[m][n];

        for(int i=0;i<m;i++){
             String str=sc.nextLine();
             String[] s=str.split(" ");
            for(int j=0;j<m;j++){
                arr[i][j]=Integer.parseInt(s[j]);
            }
        }
        System.out.print("Enter the target: ");
        int target=sc.nextInt();

        for(int i=0;i<m;i++){
            int left=0;
            int right=n-1;
            for(int j=0;j<n;j++){
                int mid=(left+(right-left))/2;

                if(arr[i][mid]==target){
                    System.out.print("Target is found ");
                    return;
                }
                else if(arr[i][mid]<target){
                    mid=mid+1;
                }
                else{
                    mid=mid-1;
                }
            }
        }
        System.out.print("NOT Found");
    }
}