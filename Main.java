// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {
//         System.out.println("hello world");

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


                // Scanner sc = new Scanner(System.in);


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



    // for(int i=1; i<=5; i++) {
    //     for(int j=1; j<=5; j++) {
    //         if (i==j || i+j==6) {
    //             System.out.print("*");
    //         } else {
    //             System.out.print( " ");
    //         }
    //     }
    //     System.out.println();
    // }



    //      *
    //      *
    //  * * * * *     
    //      *
    //      *



//     }
//  }


// default value String = null , int = 0 , double = 0.0

// method overloading  => mutliple methods of same name with different parameters 



/**
 * Main
 */
// public class Main {

    // declaration 


    // static int Largest(int a , int b) {
    //     if (a>b) {
    //         return a ;
    //     } else {
    //         return b;
    //     }
    // }


    // static int calculateFee (int tuition) {
    //     return tuition;
    // }

    // static int calculateFee(int tuition , int transport) {
    //     return tuition + transport;
    // }


    //  static int calculateFee(int tuition , int transport , int hostel) {
    //     return tuition + transport + hostel;
    // }




    // static void show(int a ) {
    //     System.out.println("integer : " + a);
    // }

    // static void show(double a) {
    //     System.out.println("double : " + a);
    // }

    // static void show(String a) {
    //     System.out.println("String : " + a);
    // }


    // static void display(int a , String b) {
    //     System.out.println(a + "  " + b);
    // }

    // static void display(String a , int b) {
    //     System.out.println(a + "  " + b);
    // }


    // static void print (int n) {
    //     if (n>5) {
    //         return ;
    //     }

    //     System.out.println(n);

    //     print(n+1);
    // }



    // static void show (int n) {
    //     if (n == 0) {
    //         return ;
    //     }

    //     System.out.println(n);
    //     show(n-1);
    // }

    // public static void main(String[] args) {
        // System.out.println(Largest(23, 77));

        // System.out.println(calculateFee(12000 , 20000 , 3000));

        // show(null);
        // show(0);
        // show(99.5);


        // display("suman", 10);
        // display(12, "riya");


        // print(2);
        // print(6);

//         show(4);





//     }

// }




/////////////////////// Array  => we can stored multipe value of same data type in a single variable 


import java.util.Arrays;

/**
 * Main
 */
public class Main {

    public static void main(String[] args) {
        // int[] arr = {10 , 12 , 13 ,14 };

        // System.out.println(arr[0]);
        // System.out.println(arr[1]);
        // System.out.println(arr[2]);
        // System.out.println(arr[3]);


        // for(int i=0; i<arr.length; i++) {
        //     System.out.println(arr[i]);
        // }


        // int [] arr;

        // arr = new int[] {10 , 20 , 30 , 40 , 50};

        // System.out.println(arr[2]);



        /// sum of the array 
        /// largest no the array 
        /// smallest no the array 
        /// print the reverse array 
        /// count the even and odd no in the array 
    

        // int[] arr = {10 , 20 , 30 , 40 , 50 , 60};

        // int start = 0;
        // int end = arr.length-1;

        // while (start < end) {
        //     int temp = arr[start];
        //     arr[start] =  arr[end];
        //     arr[end] = temp;
        //     start++;
        //     end--;
        // }

        // for (int i=0; i<arr.length; i++) {
        //     System.out.print(arr[i] + " ");
        // }


        /// search an element in an array 
        

        // int[] arr = {10 , 20 , 30 , 40 , 50 , 60};


        // int search = 40;
        // boolean found = false;

        // for (int i=0; i<arr.length; i++) {
        //     if (arr[i] == search) {
        //         found = true;
        //         System.out.println("element found at index " + i);
        //         break;
        //     }
        // }
        // if (!found) {
        //     System.out.println("element not found ");
        // }


// 2d array => row and column 
      

// int[][] arr = { {1,2,3,4} , {5,6,7,8}};

// 1 2 3 4 
// 5 6 7 8


// System.out.println(arr[0][0]);
// System.out.println(arr[0][1]);
// System.out.println(arr[0][2]);
// System.out.println(arr[0][3]);


// System.out.println(arr[1][0]);
// System.out.println(arr[1][1]);
// System.out.println(arr[1][2]);
// System.out.println(arr[1][3]);


// for(int i=0; i<arr.length; i++) {
//     for (int j=0; j<arr[i].length; j++) {
//         System.out.print(arr[i][j]  + " ");
//     }
//     System.out.println();
// }
       


/// sum of the column 
// int [][] arr = {
//     {10 , 20 , 30 , 40},
//     {11 , 22 , 33 , 44},
//     {12 ,23, 45 , 67}
// };


// for (int j=0; j<arr[0].length; j++) {
//     int sum = 0;
//     for (int i=0; i<arr.length;i++) {
//         sum += arr[i][j];
//     }
//     System.out.println("column " + (j+1) + " Sum = " + sum);
// }


// int [][] arr = {
//     {10 , 20 , 30 , 40},
//     {11 , 22 , 33 , 44},
//     {12 ,23, 45 , 67}
// };
 

// for (int i=0; i<arr.length; i++) {
//     int sum = 0;
//     for (int j=0; j<arr[i].length;j++) {
//         sum += arr[i][j];
//     }
//     System.out.println("column " + (i+1) + " Sum = " + sum);
// }



// method of array 


// int[] arr = {10 , 20 , 30 , 40};

// System.out.println(Arrays.toString(arr));


// sort => convert into ascending order 


// int[] arr = {23,1,34,56,2,67,4,9};
// Arrays.sort(arr);

// System.out.println(Arrays.toString(arr));


// BinarySearch () => find the index of an element sorted array 


// int[] arr = {2,3,4,6,12,45};

// int result = Arrays.binarySearch(arr, 12);

// System.out.println(result);


// int[] a = {10 , 20 , 30 };
// int[] b = {10 , 20 , 30 };

// System.out.println(Arrays.equals(a, b));



// int[] arr = {10 , 20 , 30 };

// int[] arr1 = Arrays.copyOf(arr, 5);

// System.out.println(Arrays.toString(arr1));


// fill => fill all array positions with the same value 

// int[] arr = new int[5];

// Arrays.fill(arr, 100);

// System.out.println(Arrays.toString(arr));



// copyOfRange => selected range of element 


// int[] arr = {10 , 20 , 30 , 40 , 50 , 60 ,70};

// int[] result = Arrays.copyOfRange(arr, 1, 4);

// System.out.println(Arrays.toString(result));

         

// int[][] arr1 = {
//     {10 , 20}, 
//     {30 , 40}
// };


// System.out.println(Arrays.deepToString(arr1));



// int[] arr = {10 , 2 , 34 , 5 , 78, 9};

// for (int i=0; i<arr.length-1; i++) {
//     for (int j=0; j<arr.length-1-i; j++){
//         if (arr[j] > arr[j+1]) {
//             int temp = arr[j];
//             arr[j] = arr[j+1];
//             arr[j+1] = temp;
//         }
//     }
// }

// System.out.println("sorted array ");

// for (int i=0; i<arr.length; i++) {
//     System.out.print(arr[i] + " ");
// }




// String => a sequence of character  , it contains alphabet , number , special character , spaces , combinations , but with " "
// string is immutable 


// String name = "java class";
// System.out.println(name);


// String age = "20";
// System.out.println(age);


// String myName = new String("suman");

// System.out.println(myName);



// String name = "java";
//  name = name.concat(" programming");
// System.out.println(name);


// // length() => total no of character in the string 


// String para = "this is my java class";

// System.out.println(para.length());


// // charAt () => return a character at a particular index 

// String subject = "Java";

// System.out.println(subject.charAt(1));


// // toUpperCase() => convert into uppercase 


// System.out.println(subject.toUpperCase());


// // toLowerCase() => convert into lowercase 


// System.out.println(subject.toLowerCase());


// // trim() => remove space from start and end 

// String city = " jaipur course ";
// System.out.println(city.trim());    
// System.out.println(city.length());

// System.out.println(city.strip());
// System.out.println(city.length());


// // equals() => compare two strings by their content 

// String a = "java";
// String b = "JAVA";

// System.out.println(a.equals(b));

// // equalsIgnoreCase() => avoid uppercase and lowercase differences 

// System.out.println(a.equalsIgnoreCase(b));

// // contains => check the characer is available or not 


// String course = "java full stack";
// System.out.println(course.contains("full"));

// System.out.println(course.contains("python"));



// // startsWith() => start with this 
// // endsWith() => end with this 

// String email = "student@gmail.com";

// System.out.println(email.startsWith("suman"));
// System.out.println(email.endsWith(".com"));


// // indexOf => to find the endex 
// System.out.println(email.indexOf("m"));

// // lastIndexOf => last index 

// System.out.println(email.lastIndexOf("m"));

// // substring => portion of the string 

// System.out.println(email.substring(8));

// // substring(startindex ,  lastindex);

// System.out.println(email.substring(7 , 16));

// // replace => 

//     System.out.println(email.replace("student" , "suman"));


//     // split => break a string into mutliple parts 

//     String data = "java,python,react,node";
//     String[] result = data.split(",");

//     for (int i=0; i<result.length; i++) {
//         System.out.println(result[i]);
//     }


//     // isEmpty () , isBlack()

//     String c = "";
//     String d = "    ";

//     System.out.println(c.isEmpty());
//     System.out.println(d.isEmpty());
//     System.out.println(d.isBlank());
//     System.out.println(c.isBlank());



// StringBuilder => it is mutable sequence of character 


// StringBuilder sb = new StringBuilder("java");
// sb.append(" programming ");
// sb.insert(0, "core");
// sb.replace(0, 4," advanced");
// sb.delete(8, 12);

// System.out.println(sb);


// insert => insert text at a position 
// delete() => delete a range 
// reverse() => reverse the content 
// replca() => replace a range 
// length() => return current length 



// String pool , and Heap memory 


// String pool is a special area associated with heap memory where java maintains reusable string literals 
// it main purpose to a avoid duplicate string objects 



// String s1 = "java";
// String s2 = "java";
// String s3 = "java";
// String s4 = new String("java");


// System.out.println(s1 == s2 );
// System.out.println(s2 == s4);
// System.out.println(s2.equals(s4));


// intern() => it is method returns the canonical pool string for the same content 



// String s5 = "java";
// String s6 = new String("java");

// String s7 = s6.intern();
// System.out.println(s5==s6);

// System.out.println(s5== s7);



// String s1 = "java";
// s1.concat( "program");
// System.out.println(s1);


// s1 = s1 + "program";
// System.out.println(s1);


// important reasons why string immutable 


// security => used in username , file path , and configuration value 
// string pool => immmutbale string can safely shared between mutiple refrences 
//  thread security => multiple thread can read the same string without changing its content 
// hashing => string hash codes can be cached because the content do not change 

// OOPs => Object oriented programming system 

// in this programming approach are organize with classes and object 

// 1. => name , roll , course , fees 

// method => attendence , exam , fees 

// class => it is bluePrint or template used to create object 
// object => an object is an instance of a class 























        






    }
}

























