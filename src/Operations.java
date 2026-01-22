import com.sun.jdi.event.ExceptionEvent;

public class Operations {

    public static double add(double firstNum, double secNum){
        return firstNum + secNum;
    }

    public static double subtract(double firstNum, double secNum){
        return firstNum - secNum;
    }

    public static double multiply(double firstNum, double secNum){
        return firstNum * secNum;
    }

    public static double divide(double firstNum, double secNum){
        if(secNum == 0){
            throw new IllegalArgumentException("Cannot divide by zero.");
        }
        return firstNum / secNum;
    }
}
