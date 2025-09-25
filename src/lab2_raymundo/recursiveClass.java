package lab2_raymundo;

public class recursiveClass {
    
    public int recursiveFunc(int n){
        if (n <= 1)
            return n;
        return recursiveFunc(n - 1) + recursiveFunc(n - 2);
    }
}
