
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


class Student {
    String name ;
    int age ;
    double marks;

    Student() {
        name = "children";
        age = 0;
        marks = 0.0;
    }

    Student(String name) {
        this.name = name;
    }

    Student(String name , int age ) {
        this.name = name ;
        this.age = age;
    }

    Student(String name , int age , double marks) {
        this.name = name;
        this.age = age ;
        this.marks = marks;
    }

    void display() {
        System.out.println(name + "  " + age + "  " + marks);
    }
}


/**
 * oop
 */
public class oop {

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display();

        Student s2 = new Student("riya");
        s2.display();

        Student s3 = new Student("riya" , 10);
        s3.display();

        Student s4 = new Student("riya" , 11 , 101);
        s4.display();
    }
}