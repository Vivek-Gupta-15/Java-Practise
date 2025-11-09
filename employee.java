public class employee {
    String name  , designation ;
    int code ;
    double basicpay , hra , da , totalpay ;

employee( int c , String n , String d , double basic ) {
    name = n ;
    designation = d ;
    code = c ;
    basicpay = basic;  

}

void calculate () {
    hra = 0.1 * basicpay ;
    da = 0.45 * basicpay ;
    totalpay = hra + da + basicpay ;
}

void display() {
    System.out.println("code : " + code + "\nName : " + name + "\nDesignaation : " + designation ) ;
    System.out.println(" \nBasic : " + basicpay + "\nHRA : " + hra + "\nDA : " + da + "\nTotal : " + totalpay ) ;
}
public static void main(String[] args) {
    employee e1 = new employee(101 , " Vivek " , "MD " , 3000000) ;

    e1.calculate();
    e1.display();
}

}


