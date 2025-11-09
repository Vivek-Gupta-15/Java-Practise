import java.util.*;

public class Greater {
    static int ternary(int a, int b, int c) {
        return a > b ? (a > c ? a : c) : (b > c ? b : c);

    }

    static int check(int a, int b, int c) {
        if (a > b) {
            if (a > c) {
                return a;
            } else {
                return c;
            }
        } else {
            if (b > c) {
                return b;
            } else {
                return c;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a , b , c;
        System.out.print("Enter the three number : ");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        sc.close();


        System.out.println("Greatest Number (ternary) :" + ternary( a , b , c));
        System.out.println("Greatest Number (check) :" + check( a , b , c));

    }
}
