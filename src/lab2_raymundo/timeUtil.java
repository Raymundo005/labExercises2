package lab2_raymundo;

public class timeUtil {
   
    public static long measureStart(){
        return System.nanoTime();
    }
    
    public static void measureEnd(long start, String taskName){
        long end = System.nanoTime();
        long msDuration = (end - start)/1000000; 
        System.out.println(taskName + " took " + msDuration + " ms.");
    }
}
