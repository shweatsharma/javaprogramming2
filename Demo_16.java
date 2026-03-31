public class Demo_16{
    static  void telljoke(){
        System.out.println("hello yrr");
    }
    static int logic(int x, int y){
        int z;
        if(x > y){
            z = x +y;

        }
        else{
            z=(x+y)*5;
        }
       // x = 568;
        return z;

    }
    public static void main(String[]args){
        int a = 2;
        int b = 5;
        int c;
        c = logic(a , b);
        System.out.println(c);
    }
}