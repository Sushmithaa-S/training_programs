import java.util.*;
public class Maxmin {
    public static void main(String[] args) {
       int arr[] = {3,4,1,2,9,5,6};
       int max = arr[0];
       int min= arr[0];
       for(int i=0;i<arr.length;i++){
        if(arr[i]>max){
            max=arr[i];
        }
        if(arr[i]<min){
            min= arr[i];
        }
       }
       System.out.println(min +" "+ max);
    }
}
