import java.util.* ;

public class prime {
  public static void main(String[] args) {
    int num ;

    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the Number : ");
    num = sc.nextInt();
    sc.close();

    boolean isPrime = true;

    if(num <= 1) {
        isPrime = false;
    } 
    else {
        for (int i = 2 ; i * i <=num ; i++){
                if(num %i == 0){
                    isPrime = false;
                    break ; 
                }
        }
    }

    if (isPrime) {
      System.out.println("It is a prime number.") ;
    }else{
      System.out.println("It is not a prime number.");
    }
  }
  
  
}

