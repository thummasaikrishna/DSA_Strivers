import java.util.*;
class upper_bound{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
       int A[] = new int[6];
        for(int i=0;i<A.length;i++){
            A[i] = sc.nextInt();
        }
        int num = sc.nextInt();
        int ans = A.length;

        int low = 0;
        int high = A.length-1;

        while(low < high){
            int mid = (low + high)/2;
            if(A[mid] >  num){
                ans = mid;
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        System.out.println("upper bound index is :"+ans);
    }
}