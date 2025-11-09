
public class person {
    String name ;
    int age ;
    double salary;

    person(String n , int a , double s) {
        name = n ;
        age = a ;
        salary = s;
    }

    void display() {
        System.out.println("Name : " + name + "\nAge : " + age + "\nSalary : " + salary ) ;
    }

    public static void main(String[] args) {
        person p = new person ("Vivek Gupta " , 20 , 5000000) ;
        p.display();
     }
}
