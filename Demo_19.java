public class Demo_19 {
    // factorial (n) = n *n-1*.....1
    // factorial(5) = 5 * 4 * 3 * 2 * 1 =120.
    static int fact(int n){
    if (n ==0 || n==1){
        return 1;
    }else {
        return n * fact(n-1);
    }  

    }
    public static void main(String[] args) {
        //int n = 5;
        System.out.println(" the value of factorial is"+ fact(8));
        

        
        // 
    }
    
}
