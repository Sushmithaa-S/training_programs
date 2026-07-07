public class Prime_or_not {
    public static void main(String[] args) {
        int a = 101;
        boolean flag = true;
        for(int i = 2; i*i<= a ;i++){
            if(a%i == 0){
                System.out.println("Not prime");
                flag= false; 
                break;
            }
        }
        if(flag){
            System.out.println("it is prime");
        }
    }
}
