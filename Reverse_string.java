public class Reverse_string {
    static void reverse(char[] arr, int left, int right){
        if(left>=right){
            return;
        }
        char temp = arr[left];
        arr[left] = arr[right];
        arr[right]= temp;

        reverse(arr, left+1, right-1);
    }
    public static void main(String args[]){
        String s = "HELLO";
        char[] arr= s.toCharArray();
        reverse(arr, 0, s.length()-1);
        System.out.println( new String(arr));
    }
}
