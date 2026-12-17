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


        // System.out.println("enter a number");
        // int num = sc.nextInt();

        // int rev = 0;

        // while (num > 0) {
        //     int digit = num%10;
        //     rev = rev *10 + digit;
        //     num = num/10;
        // }

        // System.out.println(rev);



        // check the no is palindrome or not 
        // check the armstrong no 

        // 153 => 1^3 + 5^3 + 3^3 => 153


        // System.out.println("enter a number");
        // int num = sc.nextInt();
        // int sum = 0;

        // int original = num ;

        // while (num>0) {
        //     int digit = num%10;
        //     sum = sum + (digit*digit*digit);
        //     num = num/10;
        // }


        // if (sum == original) {
        //     System.out.println("armstrong no");
        // } else {
        //     System.out.println("not ");
        // }


        // find the largest digit in the no 

        //  System.out.println("enter a number");
        // int num = sc.nextInt();


        // int max = 0;
        // while (num>0) {
        //     int digit = num%10;
        //     if (digit > max) {
        //         max = digit;
        //     }
        //     num = num/10;
        // }

        // System.out.println("largest digit : " + max);



        // nested loop => second loop depends on first loop  => because in pattern loop are according to row and column 



        // * * * * *
        // * * * * * 
        // * * * * *
        // * * * * *
        // * * * * * 


        // for (int i=1; i<=5; i++) {
        //     for (int j=1; j<=5; j++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }


        // * 
        // * * 
        // * * * 
        // * * * * 
        // * * * * * 


        // for (int i=1; i<=5; i++) {
        //     for (int j=1; j<=i; j++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }


        // * * * * * 
        // * * * *
        // * * * 
        // * * 
        // * 


        // for (int i=5; i>=1; i--) {
        //     for(int j=1; j<=i; j++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }


        // 1
        // 1 2
        // 1 2 3
        // 1 2 3 4
        // 1 2 3 4 5 



        // 5 4 3 2 1 
        // 5 4 3 2 
        // 5 4 3 
        // 5 4 
        // 5 


        // 1
        // 2 2 
        // 3 3 3 
        // 4 4 4 4
        // 5 5 5 5 5 

        // 1
        // 2 3
        // 4 5 6
        // 7 8 9 10
        // 11 12 13 14 15 

        // int num = 1;

        // for (int i=1; i<=5; i++) {
        //     for(int j=1; j<=i; j++) {
        //         System.out.print(num + " ");
        //         num++;
        //     }
        //     System.out.println();
        // }


        //     * 
        //    * * 
        //   * * * 
        //  * * * * 
        // * * * * * 


        // for (int i=1; i<=5; i++) {
        //     for (int s=1; s<=5-i; s++) {
        //         System.out.print(" ");
        //     }
        //     for (int j=1; j<=i; j++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

    //           * 
    //         * * * 
    //       * * * * * 
    //     * * * * * * * 
    //   * * * * * * * * * 


    // 2*i-1 => 1 , 3 , 5 , 7 , 9  


    // for (int i=1; i<=5; i++) {
    //     for (int s=1; s<=5-i; s++) {
    //         System.out.print("  ");
    //     }
    //     for(int j=1; j<=(2*i-1); j++) {
    //         System.out.print("* ");
    //     }
    //     System.out.println();
    // }



    
    //           * 
    //         * * * 
    //       * * * * * 
    //     * * * * * * * 
    //   * * * * * * * * * 
    //     * * * * * * * 
    //       * * * * *
    //         * * * 
    //           * 





    // * * * * *  
    // *       *
    // *       * 
    // *       * 
    // * * * * * 


    // for (int i=1; i<=5; i++) {
    //     for (int j=1; j<=5; j++) {
    //         if (i==1 || i==5 || j==1 || j==5 ) {
    //             System.out.print("*");;
    //         } else {
    //             System.out.print( " ");;
    //         }
    //     }
    //     System.out.println();
    // }


      
    //           * 
    //         *   * 
    //       *       * 
    //     *           * 
    //   *               * 
    //     *            * 
    //       *        *
    //         *    * 
    //           * 



    // for (int i=1; i<=5; i++) {
    //     for (int j=1; j<=5-i; j++) {
    //         System.out.print(" ");
    //     }
    //     for (int k=1; k<=2*i-1; k++) {
    //         if (k==1 || k==2*i-1 ) {
    //             System.out.print( "*");
    //         } else {
    //             System.out.print(" ");
    //         }
    //     }
    //     System.out.println();
    // }


    // 8 , 6 , 4 , 2 , 0     

    // *                 *
    // * *             * * 
    // * * *         * * * 
    // * * * *     * * * *
    // * * * * * * * * * * 
    // * * * *     * * * * 
    // * * *         * * * 
    // * *             * * 
    // *                 * 




    // for (int i=1; i<=5; i++) {
    //     for (int j=1; j<=i; j++) {
    //         System.out.print("*");
    //     }
    //     for (int s=1; s<=(5-i)*2; s++) {
    //         System.out.print(" ");
    //     }
    //     for (int j=1; j<=i; j++) {
    //         System.out.print("*");
    //     }
    //     System.out.println();
    // }
    //  for (int i=4; i>=1; i--) {
    //     for (int j=1; j<=i; j++) {
    //         System.out.print("*");
    //     }
    //     for (int s=1; s<=(5-i)*2; s++) {
    //         System.out.print(" ");
    //     }
    //     for (int j=1; j<=i; j++) {
    //         System.out.print("*");
    //     }
    //     System.out.println();
    // }



    //    *   *
    //     * * 
    //      *
    //     * *
    //    *   *



    for(int i=1; i<=5; i++) {
        for(int j=1; j<=5; j++) {
            if (i==j || i+j==6) {
                System.out.print("*");
            } else {
                System.out.print( " ");
            }
        }
        System.out.println();
    }



    //      *
    //      *
    //  * * * * *     
    //      *
    //      *



























        

























       










    }
 }