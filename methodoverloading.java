public class methodoverloading {
    void display(int a) {
        System.out.println("Its is a integer." + a) ;
    }
    void display(String b) {
        System.out.println("Its is a String."+b) ;

    }
    void display(double a) {
        System.out.println("Its is double."+a) ;

    }
    public static void main(String[] args) {

        methodoverloading obj = new methodoverloading() ;
       obj.display(50);
        obj.display("Vivek");
        double a = 21.5;
        obj.display(a) ;
    }
}
