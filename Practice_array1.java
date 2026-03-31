public class Practice_array1 {
    // find factorial using recursion.
    static int bitu(int b){
        if (b == 0 || b==1){
            return 1;
        
        }else{
            return b * bitu(b-1);
        }

        }
        public static void main(String[]args){
            System.out.println("the value of factorail is " + bitu(45));

        int [] marks ={12,23,45,56};
        System.out.println(marks[ 2]);
    }
    
}
