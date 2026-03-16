import java.util.*;
public class first_and_last_occurence {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int A[] = new int[7];
        for(int i=0;i<A.length;i++){
            A[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        int ans1 = -1;
        int ans2 = -1;
       for(int i=0;i<A.length;i++){
            if(A[i] == target){
                if(ans1 == -1){
            ans1 = i;
                }
        ans2 = i;
            }
       }
       System.out.println("["+ans1+","+ans2+"]");
    }
}
