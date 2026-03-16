import java.util.*;

public class floor_and_ceil_of_arrays {

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        int A[] = new int[6];

        for(int i = 0; i < A.length; i++){
            A[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        int low = 0;
        int high = A.length - 1;
        int floor = -1;

        // FLOOR
        while(low <= high){

            int mid = (low + high)/2;

            if(A[mid] <= target){
                floor = A[mid];
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }

        System.out.println("Floor: " + floor);

        // reset
        low = 0;
        high = A.length - 1;
        int ceil = -1;

        // CEIL
        while(low <= high){

            int mid = (low + high)/2;

            if(A[mid] >= target){
                ceil = A[mid];
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }

        System.out.println("Ceil: " + ceil);
    }
}