
// OOPs => Object oriented programming system 

// in this programming approach are organize with classes and object 

// 1. => name , roll , course , fees 

// method => attendence , exam , fees 

// class => it is bluePrint or template used to create object 
// object => an object is an instance of a class 

// in class variable => instance variable;


// constructor => a constructor is a special member of a class tat is used to initialize an object 
// constructor name always same as class name 
// it has no return type 


// types of contructor 
// 1. default 
// 2. no - argument 
// parameterized constructor 


// this keyword => it identifier the current object instance variable 


// constructor overloading => multipe constructor in the same class with different parameters







// class Student {
//     String name ;
//     int age ;
//     int roll ;
//     static String college = "IIT";


//     void study() {
//         System.out.println( name + " is studying");
//     }

//     void attendence() {
//         System.out.println("student is attending class");
//     }

//     void display() {
//         System.out.println("Name : " + name);
//         System.out.println("Age :" + age);
//         System.out.println("Roll no : " + roll);
//         System.out.println(college);
//     }
// }

// public class oop {
//     public static void main(String[] args) {
//         System.out.println("oop");

//         Student s1 = new Student();
//         s1.name = "suman";
//         s1.age = 12;
//         s1.roll = 123;

//         s1.study();
//         s1.attendence();
//         s1.display();

//         Student s2 = new Student();
//         s2.name = "riya";
//         s2.age = 13;
//         s2.roll = 145;

//         s2.study();
//         s2.display();

//     }
// }




// class Student {
//     String name ;
//     int roll;


//     Student() {
//         name = "suman";
//         roll = 101;
//     }


//     void display() {
//         System.out.println(name);
//         System.out.println(roll);
//     }
// }


// /**
//  * oop
//  */
// public class oop {
//     public static void main(String[] args) {
//          Student s1 = new Student();
//          s1.display();
//     }
   
    
// }


// class Student {
//     String name ;
//     int roll;
// }


// /**
//  * oop
//  */
// public class oop {

//     public static void main(String[] args) {
//         Student s1 = new Student();
//         System.out.println(s1.name);
//         System.out.println(s1.roll);
//     }
// }



// class Student {
//     String name ;
//     int age ;

//     Student(String name , int age ){
//        this.name = name;
//        this.age = age;
//     }

//     void display() {
//         System.out.println("Name : " + name);
//         System.out.println("Age : " + age);
//     }
// }

// /**
//  * oop
//  */
// public class oop {

//     public static void main(String[] args) {
//         Student s1 = new Student("suman" , 101);
//         s1.display();
//     }
// }


// class Student {
//     String name ;
//     int age ;
//     double marks;

//     Student() {
//         name = "children";
//         age = 0;
//         marks = 0.0;
//     }

//     Student(String name) {
//         this.name = name;
//     }

//     Student(String name , int age ) {
//         this.name = name ;
//         this.age = age;
//     }

//     Student(String name , int age , double marks) {
//         this.name = name;
//         this.age = age ;
//         this.marks = marks;
//     }

//     void display() {
//         System.out.println(name + "  " + age + "  " + marks);
//     }
// }


// /**
//  * oop
//  */
// public class oop {

//     public static void main(String[] args) {
//         Student s1 = new Student();
//         s1.display();

//         Student s2 = new Student("riya");
//         s2.display();

//         Student s3 = new Student("riya" , 10);
//         s3.display();

//         Student s4 = new Student("riya" , 11 , 101);
//         s4.display();
//     }
// }




// static keyword => it means that a member belongs to the class rather than an individual object 



// oops 4 main pillars 

// 1. encapsulation 
// 2. inheritance 
// 3. abstractraction 
// 4. polymorphism 


// 1. encapsulation => IT means wrapping data (variable) and methods together insde a single classs and access to this data 

// how to access this private data 
// private variable 
// public getter and setter method 




// class Student {
//     private String name ;
//     private int age ;

//     public void setname(String name ) {
//         this.name = name;
//     }

//     public String getName() {
//         return name ;
//     }

//     public void setAge(int age) {
//         if (age >=18) {
//             this.age = age;
//         } else {
//             System.out.println("invalid age ");
//         }
//     }
//     public int getAge() {
//         return  age;
//     }
// }


// /**
//  * oop
//  */
// public class oop {

//     public static void main(String[] args) {
//         Student s1 = new Student();
//         s1.setname("suman");
//         s1.setAge(22);

//         System.out.println(s1.getName());
//         System.out.println(s1.getAge());
//         }
// }



// class BankAccount {
//     private String accountHolder;
//     private double balance;

//     BankAccount(String accountHolder , double balance) {
//         this.accountHolder = accountHolder;
//         if (balance >=0) {
//             this.balance = balance;
//         }
//     }

//     public String getAccountHolder() {
//         return accountHolder;
//     }

//     public  double getbalance() {
//         return balance;
//     }

//     public void deposit(double amount) {
//         if (amount > 0) {
//             balance += amount;
//             System.out.println("deposit successfully");
//         } else {
//             System.out.println("invalid deposit amount");
//         }
//     }

//     public void withdraw(double amount) {
//         if (amount <= 0) {
//             System.out.println("invalid withdraw amount");
//         } else if (amount > balance) {
//             System.out.println("insufficient balance");
//         } else {
//             balance -=amount;
//             System.out.println("withdraw successfully");
//         }
//     }
// }


// /**
//  * oop
//  */
// public class oop {

//     public static void main(String[] args) {
//         BankAccount acc =new BankAccount("suman", 10000);
//         System.out.println("Name : "+  acc.getAccountHolder());
//         System.out.println("Intial balance " + acc.getbalance());

//         acc.deposit(2000);

//         System.out.println("final balance " + acc.getbalance());

//         acc.withdraw(4000);
//         System.out.println("final balance " + acc.getbalance());




//     }
// }






// Inheritance => inheritance is a mechanism in java through wgich one class can acquie the proerties and method of another class 

// parent class => base class 
// child class => derived class


// types of inheritance 

// 1. single inheritance => a => b
// 2. multiple inheritance => a => c <= b 
// 3. multilevel inheritance => a -> b -> c 
// 4. hierarchical inheritance => a -> b , c , d 
// 5. hybrid inheritance =>   a-> b -> d
//                            c -> d 


// class Person {
//     String name ;
//     int age ;

//     void displayPerson() {
//         System.out.println("Name : " + name);
//         System.out.println("Age : " + age);
//     }
// }

// class Student extends  Person {
//     int roll ;
//     String course;

//     void display() {
//         System.out.println("Roll no : " + roll);
//         System.out.println("Course : " + course);
//     }
// }


// /**
//  * oop
//  */
// public class oop {

//     public static void main(String[] args) {
//         Student s1 = new Student();

//         s1.name = "suman";
//         s1.age = 12;
//         s1.roll = 1234;
//         s1.course = "java";


//         s1.displayPerson();
//         s1.display();
//     }
// }




// class Person {
//     void personDetail() {
//         System.out.println("i am a person");
//     }
// }

// class Student extends Person {
//     void StudentDetails(){
//         System.out.println("i am student");
//     }
// }


// class collegeStd extends  Student{
//     void collegeStudent() {
//         System.out.println("i am college std ");
//     }
// }



// /**
//  * oop
//  */
// public class oop {

//     public static void main(String[] args) {
//         collegeStd cs = new collegeStd();

//         cs.personDetail();
//         cs.StudentDetails();
//         cs.collegeStudent();
//     }
// }




// class employee {
//     void login() {
//         System.out.println("employee logged in");
//     }
// }

// class developer extends  employee{
//     void writecode() {
//         System.out.println("developer writing code");
//     }
// }

// class Trainer extends employee{
//     void teach() {
//         System.out.println("trainer is teaching java");
//     }
// }


// /**
//  * oop
//  */
// public class oop {

//     public static void main(String[] args) {
//         developer d = new developer();
//         d.login();
//         d.writecode();

//         Trainer t = new Trainer();
//         t.login();
//         t.teach();
//     }
// }




// parent 1    parent 2 
//       child 

// class a ()

// class b {}

// class c extends a , b {}



// the super keyword => it refers to the immediate parent class   of the current object 




// class Parent {
//     String name = "parent class ";

//     Parent(String name ) {
//         System.out.println("Person : " + name);
//     }
//     void show () {
//         System.out.println("parent show method ");
//     }
// }

// class child extends Parent {
//     String name = "child class";

//     child() {
//         super("suman");
//         System.out.println("student constructor");
//     }

//     void show() {
//         System.out.println("child show method");
//     }

//     void display() {
//         System.out.println(name);
//         System.out.println(super.name);
//         show();
//         super.show();
//     }
    
// }


// /**
//  * oop
//  */
// public class oop {

//     public static void main(String[] args) {
//         child c = new child();
//         c.display();
//     }
// }



// interface Login{
//     void login();
// }

// interface Payment{
//     void makePayment();
// }


// class Customer implements Login , Payment {
//     public void login() {
//         System.out.println("customer logged in");
//     }
//     public void makePayment() {
//         System.out.println("payment successfully ");
//     }
// }


// /**
//  * oop
//  */
// public class oop {

//     public static void main(String[] args) {
//         Customer c = new Customer();
//         c.login();
//         c.makePayment();
//     }
// }


// class Person {
//     void personDetail() {
//         System.out.println("person detals");
//     }
// }

// class Student extends Person{
//     void StudentDetails() {
//         System.out.println("student details");
//     }
// }

// interface sports {
//     void play();
// }

// interface exam {
//     void givenexam();
// }

// class collegeStudent extends Student implements sports , exam{
//     public void play() {
//         System.out.println("playing creckit");
//     }

//     public void givenexam() {
//         System.out.println("giving java exam");
//     }

//     void collegeStd() {
//         System.out.println("college student details");
//     }
// }

// /**
//  * oop
//  */
// public class oop {

//     public static void main(String[] args) {
//         collegeStudent cs = new collegeStudent();

//         cs.personDetail();
//         cs.StudentDetails();
//         cs.play();
//         cs.givenexam();
//         cs.collegeStd();
//     }
// }



// polymorphism  => it means one thing having multiple forms 

// types of polymorphism 
// 1. complie-time polymorphism  => method overloading 
// 2. runtime polymorphism  => method overriding 


// 1. compile time => the same method name but different parameters lists ,
//  no of parameters
//  type of parameters
//  order of parameters types 

// class calculator {
//     int add(int a , int b) {
//         return a + b;
//     }

//     int add(int a , int b , int c ) {
//         return a + b+ c;
//     }
// }

// /**
//  * oop
//  */
// public class oop {

//     public static void main(String[] args) {
//         calculator c = new calculator();

//         System.out.println(c.add(10, 30 , 40));
//     }
// }


// class calculator {
//     int add(int a , int b) {
//         return a + b;
//     }

//     double add (double a , double b) {
//         return a + b;
//     }

//     String add(String a , String b) {
//         return a + b;
//     }
// }

// /**
//  * oop
//  */
// public class oop {

//     public static void main(String[] args) {
//         calculator c = new calculator();
//         System.out.println(c.add(10, 20));
//         System.out.println(c.add(99.8,12.4));
//         System.out.println(c.add("java ", "programmig"));
//     }
// }
//class student {
    // void display(String name , int age) {
    //     System.out.println(name + " " + age);
    // }

    // void display(int age , String name) {
    //     System.out.println(age + " " + name);
    // }




    // int show () {
    //     return 10;
    // }

    // double show() {
    //     return 10.9;
    // }
    
//}

/**
 * oop
 */
// public class oop {

//     public static void main(String[] args) {
//         student s = new student();
        // s.display(123, "suman");
        // s.display("siya", 23);
//     }
// }



// rules method overloading 

// 1. same method name , different parameter 
// 2. changing only return type is not method overloading 
// 3. overloading can happen in same class or an inherited class 
// 4. static method can also be overloading
// 5. constructor can also be overloaded 




// runtime polymorphism => method overriding => when a child class provides its own implements of a method already defined in a parent class , it is called method overriding



// rules 
// 1. parent and child classes must have inheritance relationship 
// 2. the method name must be same 
// 3. parameter list must be same 
// 4. the return type must be same 
// 5. overriding method cannot reduce the visibility of parent method 


class Employee {
    void work() {
        System.out.println("employee is working");
    }
}

class developer extends  Employee {
    void work() {
        System.out.println("developer is writing code ");
    }
}


class Trainer extends  Employee{
    void work () {
        System.out.println("trainer is teaching java");
    }
}

/**
 * oop
 */
public class oop {

    public static void main(String[] args) {
        Employee e ;

        e = new developer();
        e.work();


        e = new Trainer();
        e.work();

        e = new Employee();
        e.work();


    }
}