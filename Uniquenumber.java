public class Uniquenumber {
    public static boolean isUnique(int i){
        int[] arr= new int[10];
         while(i!=0){
                arr[i%10]++;
                i/=10;
            }
            for(int j: arr){
                if( j>1 ){
                    return false;
                }
            }
            return true;
    }
    public static void main(String[] args) {
        int a = 109; int b=123;
        int count=0;
        
        for(int i=a;i<=b;i++){
           if(isUnique(i)){
            count++;
           }
        }
        System.out.println(count);
    }
}
