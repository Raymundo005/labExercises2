package lab2_raymundo;


public class Lab2_Raymundo {

    
    public static void main(String[] args) {  
        int number = 10;
        
        IterationClass iterative = new IterationClass();
        recursiveClass recursive = new recursiveClass();
        
        // for iterative sequence
        long start1 = timeUtil.measureStart();
        int result1 = iterative.IterationFunction(number);
        System.out.println("Iterative Fibonacci(" + number + ") = " + result1);
        timeUtil.measureEnd(start1, "Iterative Fibonacci");
        
        // for recursive sequence
        long start2 = timeUtil.measureStart();
        int result2 = recursive.recursiveFunc(number);
        System.out.println("Recursive Fibonacci(" + number + ") = " + result2);
        timeUtil.measureEnd(start2, "Recursive Fibonacci");
    }
    
}
