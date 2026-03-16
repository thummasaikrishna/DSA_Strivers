import java.util.*;
public class count_number_of_occurence {
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int A[] = new int[7];
    for(int i=0;i<A.length;i++){
        A[i] = sc.nextInt();
    }
    int target = sc.nextInt();
    int count = 0;
    int k=0;
    while(k < A.length){
        if(A[k] == target){
            count++;
        }
        k++;
            System.out.println(count);
    }
  }
}
