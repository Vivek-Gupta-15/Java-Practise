    class stop {
        void st() {
            System.out.println(" Car is stopped. " ) ; 
        }
    }


class car extends stop {
    void run() {
        System.out.println("Car is running.") ;
    }
}
class road extends car{
    void rod() {
        System.out.println("OOe terii Gaaddi toh thook gayi yrr. .") ;

    }
}

public class multilevelinheritance {
    public static void main(String[] args) {
        road r = new road();
        r.run();
        r.rod();
        r.st();
    }
}

