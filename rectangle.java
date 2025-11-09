public class rectangle {
    double length , breadth ;

    void solve(double b , double l) {
        length = l;
        breadth = b;
    }
    double Area() {
        return length * breadth ;
    }

    public static void main(String[] args) {
        rectangle r = new rectangle() ;
        r.solve(30 , 15) ;
        System.out.println(r.Area()) ;
    }
}
