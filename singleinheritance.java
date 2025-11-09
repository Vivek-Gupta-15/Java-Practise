class car {
    void run() {
        System.out.println("Car is running.") ;
    }
}
class road extends car{
    void rod() {
        System.out.println("Meri Gaaddi  Meena di fuddi .") ;

    }
}

public class singleinheritance {
    public static void main(String[] args) {
        road r = new road();
        r.run();
        r.rod();
    }
}
