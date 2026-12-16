import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("hello world");

        // for (int i=1; i<=10; i++) {
        //     System.out.println(i);
        // }


        // int i=1; 
        // while (i<=0) {
        //     System.out.println(i);
        //     i++;
        // }


        // int i=1;
        // do {
        //     System.out.println(i);
        //     i++;
        // } while(i<=0);


        // for (int i=1; i<=10; i++) {
        //     if (i%5==0) {
        //         break;
        //     }
        //     System.out.println(i);
        // }



        // for (int i=1; i<=10; i++) {
        //     if (i%3==0) {
        //         continue;
        //     }
        //     System.out.println(i);
        // }


         // for(int i=1; i<=10; i++) {
        //     System.out.println("5 X " + i + " = " + 5*i );
        // }


                Scanner sc = new Scanner(System.in);


        // print reverse counting 100 to 1 
        // print all the even no between 1 to 50 
        // print the table of 5  => 5 X 1 = 5 
        // calculate the sum of the no between 1 to 100
        // calculate the factorial of a number 
        // count how many even and odd no between a number 



        // System.out.println("enter a number");
        // int num = sc.nextInt();
        // int fact = 1;

        // for (int i=1; i<=num; i++) {
        //     fact = fact*i;
        // }
        // System.out.println(fact);



        // System.out.println("enter a no");
        // int num = sc.nextInt();
        // int even = 0 ;
        // int odd = 0;


        // for (int i=1; i<=num; i++) {
        //     if (i%2==0) {
        //         even++;
        //     }else {
        //         odd++;
        //     }
        // }

        // System.out.println("even no : " + even);
        // System.out.println("odd no : "+ odd);



        // reverse a number => 63872 => 27836


        System.out.println("enter a number");
        int num = sc.nextInt();
        int rev = 0;

        while (num > 0) {
            int digit = num%10;
            rev = rev *10 + digit;
            num = num/10;
        }

        System.out.println(rev);

        

























       










    }
 }