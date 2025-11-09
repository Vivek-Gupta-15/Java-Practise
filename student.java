class person{
    String name ;
    int age ;

    person(String n , int a ) {
        name = n ;
        age = a;
    }
    void display() {
        System.out.print("Name : " + name + " \nAge : " + age ) ;
    }
    
}
class kid extends person{
    int rollno ;

    kid(String n , int a, int roll){
        super(n ,a) ;
        rollno = roll ;
    }
    void displaykid() {
        System.out.println("\nRoll No. : "  + rollno) ;
    }
}

public class student {
    public static void main(String[] args) {
        kid k = new kid("Rajni" , 20 , 45) ;
        k.display() ;

        k.displaykid() ;

    }
}
