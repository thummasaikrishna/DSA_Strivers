import java.util.*;
public class search_insert_position {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int A[] = new int[4];
        for(int i=0;i<A.length;i++){
            A[i] = sc.nextInt();
        }
        int target = sc.nextInt();

        int low = 0;
        int high = A.length-1;
        int ans = A.length-1;
        while(low < high){
            int mid = (low+high)/2;
            if(A[mid] >= target){
            ans = mid;
            high = mid-1;
            }else{
            low = mid+1;
        }
    }
        System.out.println(ans);
    }
}
