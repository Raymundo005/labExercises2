package lab2_raymundo;

public class IterationClass{
    
    public int IterationFunction(int n){
        int first = 0, second = 1;
        for(int i = 2; i<= n; i++){
          int next = first + second;
            first = second;
            second = next;
        }
        if (n > 0){
            return second;
        }
        else
        {
            return 0;
        }
     }
}
