import java.util.*;
public class Array_Sum_Avg {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        double sum=0 ; /* gave sum in float so that we can get accurate avg not round off value!. */
        double avg;
        int arr [] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
            sum+=arr[i];
        }
        avg=sum/n;
        System.out.println("Sum : "+sum);
        System.out.println("Average : "+avg);
    }
}
