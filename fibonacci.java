// import java.util.*;

public class fibonacci {
   static  void fibo(int num){
    int a=0 , b=1 , sum ;


        for( int i =0 ; i <= num ; i++ ){
            System.out.println(a);

            sum  = a +b;
            a = b;
            b = sum ;
        }
    }
    public static void main(String[] args){
            fibo(15);
    }
    
}
