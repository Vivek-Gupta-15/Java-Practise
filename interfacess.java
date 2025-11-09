interface A {
    int A_CONST = 10;
    void displayA() ;
}

interface A1 extends A {
    int A1_CONST = 20 ;
    void displayA1() ;

}
interface A2 extends A {
    int A2_CONST = 30 ;
    void displayA2() ;

}
interface A12 extends A1 , A2 {
    int A12_CONST = 40 ;
    void displayA12() ;

}
class B implements A12 {
    public void displayA() {
        System.out.println("constant from A: " + A_CONST) ;
    }
     public void displayA1() {
        System.out.println("constant from A1: " + A1_CONST) ;
    }
     public void displayA2() {
        System.out.println("constant from A2: " + A2_CONST) ;
    }
     public void displayA12() {
        System.out.println("constant from A12: " + A12_CONST) ;
    }
}


public class interfacess {
    public static void main(String[] args) {
        B obj = new B() ;
        obj.displayA();
        obj.displayA1();
        obj.displayA2();
        obj.displayA12();
    }
}
