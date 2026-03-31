import java.util.Scanner;
public class Practice_1 {
    public static void main(String[] args) {

        // que num 1.check odd or even.
      /*    System.out.println("enter your num ");
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        if(i% 2 == 0){
            System.out.println("num is even");

        }else{
            System.out.println("num is odd");
        }*/
       
        //que num 2.
       // find the greatest num
         Scanner sc = new Scanner(System.in);
        System.out.println("enter you first num");
        int a = sc.nextInt();
        System.out.println("enter your second num");
        int b = sc.nextInt();
        if(a>b){
            System.out.println("first num is greater");
        }else{
            System.out.println("num second is greater");
        }

        // que num .3
        // find the greatest num in 3 num .
        /*   Scanner sc = new Scanner(System.in);
         System.out.println("enter your num1");
         int a = sc.nextInt();
         System.out.println("enter your num2");
         int b = sc.nextInt();
         System.out.println("enter your num3");
         int c = sc.nextInt();
         if(a>=b && a>=c){
            System.out.println("num1 is greater");
         }else if (b>=a && b>=c){
            System.out.println("num2 is greater");
         }else if(a==b&& b==c){
            

         }
         else {
            System.out.println("num3 is greater");
         }*/

       
       

       // que num 4.
       // week day print using switch.
       // Scanner sc = new Scanner(System.in);
       System.out.println("enter you num 1-7");
       int day = sc.nextInt();

       switch (day) {
        case 1:
            System.out.println("MONDAY");
            break;
        case 2:
            System.out.println("TUESDAY");
            break;
        case 3:
            System.out.println("WEDNESDAY");
            break;
        case 4:
            System.out.println("THURSDAY");
            break;
        case 5:
            System.out.println("FRIDAY");
            break;
        case 6:
            System.out.println("SATURDAY");
            break;
        case 7:
            System.out.println("SUNDAY");
            break;
       
        default:
            System.out.println("you enter a invilid num");
            break;
         }
          // print 1-100.
        
           /*  for(int i = 1; i<=100;i++){
                System.out.println(i);
            }*/

            // tabel
           /* for(int b = 3;b<=30;b+=3){
                System.out.println(b);

            }*/

                // reverse num.
          /*   for(int c =10;c>=1;c--){
                System.out.println(c);
            }*/




        
    }
    
}


