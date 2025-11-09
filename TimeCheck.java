import java.util.*;

class InvalidTimeException extends Exception{
    public InvalidTimeException(String message) {
        super(message) ;
    }
}

public class TimeCheck {
    
    static void validateTime(String time) throws InvalidTimeException {

        if(!time.contains(":")) {
            throw new InvalidTimeException("Invalid formaat! , Use HH:MM (24-Hour format).") ;
        } 
        String[] parts = time.split(":") ;
        if(parts.length !=2) {
            throw new InvalidTimeException("Time must have one ':' seperator. ") ;
        }

        try{
            int hour = Integer.parseInt(parts[0]) ;
            int minute = Integer.parseInt(parts[1]) ;

            if(hour < 0 || hour > 23 ) {
                throw new InvalidTimeException("Hour must be between 0 and 23. ") ;
            }
            if(minute < 0 || minute > 59 ) {
                throw new InvalidTimeException("Minute must be between 0 and 59.") ;
            }

            System.out.println("valid Time Entered : " + time ) ;

        }
        catch (NumberFormatException e){
            throw new InvalidTimeException("Hour and Minute must be numbers.") ;

        }
    } 

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in) ;

        System.out.print("Enter time in 24-hour format (HH:MM) :");
        String input = sc.nextLine();

        try {
            validateTime(input) ;
        }
        catch (InvalidTimeException e){
           System.out.println("Error : " + e.getMessage()) ; 
        }
        sc.close() ;
    }
}
