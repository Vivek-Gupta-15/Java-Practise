public class gcd {
    static int gcc(int num1 , int num2){
        int hcf = num1  ;
        while( num2!=0) {
            int temp = num2;
            num2 = hcf%num2 ;
            hcf = temp;
        
        }
        return hcf;

    }
    public static void main(String[] args){
        System.out.println(gcc(16 , 457));
    }
}
