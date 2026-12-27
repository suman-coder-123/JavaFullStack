import java.util.*;

/**
  * Collection
  */
 public class CollectionDemo {
 
    public static void main(String[] args) {
        //  Array
        // int[] numbers = {10, 20, 30 , 40 };

        // // Collection
        // ArrayList<Integer> list = new ArrayList<>();

        // list.add(10);
        // list.add(20);
        // list.add(30);
        // list.add(40);
        // list.add(20);

        // System.out.println("Array length: " + numbers.length);

        // System.out.println("Collection size: " + list.size());
        // System.out.println("helloooooooo");



      

        // Collection<Integer> numbers = new ArrayList<>();

        // numbers.add(50);
        // numbers.add(10);
        // numbers.add(30);

        // System.out.println(numbers);

        // List<Integer> marks = new ArrayList<>(numbers);

        // Collections.sort(marks);

        // System.out.println(marks);


        // Collection<Integer> numbers = new ArrayList<>();

        // numbers.add(50);
        // numbers.add(20);
        // numbers.add(30);

        // System.out.println(numbers);

        // List<Integer> num = new ArrayList<>(numbers);

        // Collections.sort(num);
        // System.out.println(num);


// //         - Collection is the interface.
// // - ArrayList is the implementation class.
// // - Collections.sort() performs sorting.

// Collection<String> courses = new ArrayList<>();

//         courses.add("Java");
//         courses.add("Python");
//         courses.add("MERN");

//         System.out.println(courses);

//         System.out.println(courses.contains("Java"));

//         System.out.println(courses.size());

//         courses.remove("Python");

//         System.out.println(courses);

//         courses.clear();

//         System.out.println(courses.isEmpty());










        // ArrayList<Integer> marks = new ArrayList<>();

        // marks.add(85);
        // marks.add(90);
        // marks.add(78);
        // marks.add(95);

        // int total = 0;

        // for (Integer mark : marks) {
        //     total = total + mark;
        // }



        // double average = (double) total / marks.size();

        // System.out.println("Student Marks: " + marks);
        // System.out.println("Total Marks: " + total);
        // System.out.println("Average Marks: " + average);


        //  List<String> students = new ArrayList<>();

        // // Add elements
        // students.add("Rahul");
        // students.add("Priya");
        // students.add("Aman");

        // // Add at a particular index
        // students.add(1, "Sneha");

        // System.out.println("Students: " + students);  

        // // Get element
        // System.out.println("Student at index 0: " + students.get(0));

        // // Update element
        // students.set(0, "Rohit");

        // // Search element
        // System.out.println("Contains Aman: " + students.contains("Aman"));

        // // Remove element
        // students.remove("Priya");

        // // Size
        // System.out.println("Total students: " + students.size());

        // System.out.println("Final List: " + students);



        // ArrayList<String> students = new ArrayList<>();

        // // Adding students
        // students.add("Rahul");
        // students.add("Priya");
        // students.add("Aman");
        // students.add("Sneha");

        // // Display
        // System.out.println("Students: " + students);

        // // Get
        // System.out.println("Index 1: " + students.get(1));

        // // Update
        // students.set(1, "Neha");

        // // Insert
        // students.add(2, "Rohit");

        // // Remove
        // students.remove("Aman");

        // // Search
        // System.out.println("Contains Rahul: "
        //         + students.contains("Rahul"));

        // // Size
        // System.out.println("Total Students: " + students.size());

        // // Final output
        // System.out.println("Final List: " + students);


        //   ArrayList<String> students = new ArrayList<>();

        // students.add("Rahul");
        // students.add("Priya");
        // students.add("Aman");

        // for (String student : students) {
        //     System.out.println(student);
        // }


        // ArrayList<String> students = new ArrayList<>();

        // students.add("Rahul");
        // students.add("Priya");
        // students.add("Aman");
        // students.add("Sneha");

        // Iterator<String> itr = students.iterator();

        // while (itr.hasNext()) {

        //     String student = itr.next();

        //     System.out.println(student);

        // }

  


        // ArrayList<String> students = new ArrayList<>();

        // students.add("Rahul");
        // students.add("Aman");
        // students.add("Priya");
        // students.add("Raj");
        // students.add("Sneha");

        // Iterator<String> itr = students.iterator();

        // while (itr.hasNext()) {

        //     String student = itr.next();

        //     if (student.length() < 5) {
        //         itr.remove();
        //     }
        // }

        // System.out.println(students);








        //  ArrayList<String> students = new ArrayList<>();

        // students.add("Rahul");
        // students.add("Priya");
        // students.add("Aman");
        // students.add("Sneha");

        // ListIterator<String> itr = students.listIterator();

        // System.out.println("Forward Direction:");

        // while (itr.hasNext()) {
        //     System.out.println(itr.next());
        // }

        // System.out.println("Backward Direction:");

        // while (itr.hasPrevious()) {
        //     System.out.println(itr.previous());
        // }




        // ArrayList<String> students = new ArrayList<>(
        //    Arrays.asList("rahul" , "aman" , "priya" , "siya")
        // );


        // ListIterator<String> itr = students.listIterator();

        // while (itr.hasNext()) {
        //   int index = itr.nextIndex();
        //   String name = itr.next();

        //   System.out.println(name + " = " + index);
        // }

        






       






        // ArrayList<String> students = new ArrayList<>();

        // students.add("Rahul");
        // students.add("Priya");
        // students.add("Aman");

        // ListIterator<String> itr = students.listIterator();

        // while (itr.hasNext()) {

        //     String name = itr.next();

        //     if (name.equals("Priya")) {
        //         itr.set("Priya Sharma");
        //     }
        // }

        // System.out.println(students);


        //  ArrayList<String> students = new ArrayList<>();

        // students.add("Rahul");
        // students.add("Priya");
        // students.add("Aman");

        // students.forEach(student -> {
        //     System.out.println(student);
        // });


        // sort in ascending order 
        //  ArrayList<Integer> marks = new ArrayList<>();

        // marks.add(85);
        // marks.add(45);
        // marks.add(95);
        // marks.add(65);
        // marks.add(75);

        // Collections.sort(marks);

        // System.out.println(marks);






        //   ArrayList<Integer> marks = new ArrayList<>();

        // marks.add(85);
        // marks.add(45);
        // marks.add(95);
        // marks.add(65);
        // marks.add(75);

        // Collections.sort(marks, Collections.reverseOrder());

        // System.out.println(marks);


        //  ArrayList<String> students = new ArrayList<>();

        // students.add("Rahul");
        // students.add("Aman");
        // students.add("Priya");
        // students.add("Neha");

        // Collections.sort(students);

        // System.out.println(students);


       // // . Sorting using Lambda Expression

        //   ArrayList<Integer> marks = new ArrayList<>(
        //         Arrays.asList(85, 45, 95, 65, 75)
        // );

        // // Ascending
        // marks.sort((a, b) -> a - b);

        // System.out.println("Ascending: " + marks);

        // // Descending
        // marks.sort((a, b) -> b - a);

        // System.out.println("Descending: " + marks);





        // ArrayList<String> students = new ArrayList<>(
        //         Arrays.asList("Rahul", "Priya", "Aman", "Neha")
        // );

        // System.out.println(students.contains("Priya"));
        // System.out.println(students.contains("Rohit"));



        //   ArrayList<String> students = new ArrayList<>(
        //         Arrays.asList("Rahul", "Priya", "Aman", "Neha")
        // );

        // Collections.reverse(students);

        // System.out.println(students);








        /////////////remove duplicate withour method 
        /// 
        
        // ArrayList<Integer> numbers = new ArrayList<>(
        //         Arrays.asList(10, 20, 30, 10, 40, 20, 50)
        // );

        // ArrayList<Integer> unique = new ArrayList<>();

        // for (Integer num : numbers) {

        //     if (!unique.contains(num)) {
        //         unique.add(num);
        //     }
        // }

        // System.out.println(unique);





        ////////////// min and max no 
        


        // ArrayList<Integer> marks = new ArrayList<>(
        //         Arrays.asList(85, 45, 95, 65, 75)
        // );

        // int largest = marks.get(0);
        // int smallest = marks.get(0);

        // for (int mark : marks) {

        //     if (mark > largest) {
        //         largest = mark;
        //     }

        //     if (mark < smallest) {
        //         smallest = mark;
        //     }
        // }

        // System.out.println("Largest: " + largest);
        // System.out.println("Smallest: " + smallest);



        // ArrayList<Integer> numbers = new ArrayList<>(
        //         Arrays.asList(10, 20, 30, 20, 50)
        // );

        // System.out.println("Maximum: " +
        //         Collections.max(numbers));

        // System.out.println("Minimum: " +
        //         Collections.min(numbers));

        // System.out.println("Frequency of 20: " +
        //         Collections.frequency(numbers, 20));

        // Collections.swap(numbers, 0, 2);

        // System.out.println("After swapping: " + numbers);














        // LinkedList<String> students = new LinkedList<>();

        // students.add("Rahul");
        // students.add("Priya");

        // students.addFirst("Aman");
        // students.addLast("Sneha");

        // System.out.println(students);


        // LinkedList<String> students = new LinkedList<>();

        // students.add("Rahul");
        // students.add("Priya");
        // students.add("Aman");
        // students.add("Sneha");

        // students.removeFirst();
        // students.removeLast();

        // System.out.println(students);

        //   System.out.println(students.get(1));

        // students.set(1, "Sneha");

        // System.out.println(students);

        // System.out.println(students.contains("Priya"));
        // System.out.println(students.indexOf("Aman"));



        //  // Normal for loop
        // for (int i = 0; i < students.size(); i++) {
        //     System.out.println(students.get(i));
        // }

        // // Enhanced for loop
        // for (String name : students) {
        //     System.out.println(name);
        // }

        // // Iterator
        // Iterator<String> itr = students.iterator();

        // while (itr.hasNext()) {
        //     System.out.println(itr.next());
        //}








        //   Queue<String> students = new LinkedList<>();

        // // Add students
        // students.offer("Rahul");
        // students.offer("Priya");
        // students.offer("Aman");

        // System.out.println("Queue: " + students);

        // // Check first student
        // System.out.println("First: " + students.peek());

        // // Remove first student
        // System.out.println("Removed: " + students.poll());

        // System.out.println("Updated Queue: " + students);





        // Deque<String> students = new LinkedList<>();

        // // Insert at rear
        // students.addLast("Rahul");
        // students.addLast("Priya");

        // // Insert at front
        // students.addFirst("Aman");

        // System.out.println(students);

        // // Remove from front
        // students.removeFirst();

        // // Remove from rear
        // students.removeLast();

        // System.out.println(students);



        //  Deque<String> stack = new ArrayDeque<>();

        // stack.push("Rahul");
        // stack.push("Priya");
        // stack.push("Aman");

        // System.out.println(stack);

        // System.out.println(stack.pop());

        // System.out.println(stack);








        // PriorityQueue<Integer> numbers = new PriorityQueue<>();

        // numbers.offer(50);
        // numbers.offer(10);
        // numbers.offer(40);
        // numbers.offer(20);
        // numbers.offer(30);

        // System.out.println(numbers);

        // System.out.println("First element: " + numbers.peek());

        // System.out.println("Removed: " + numbers.poll());

        // System.out.println("After removal: " + numbers);






        // ArrayDeque<String> students = new ArrayDeque<>();

        // students.add("Rahul");
        // students.add("Priya");
        // students.add("Aman");

        // System.out.println(students);




        // ArrayDeque<String> students = new ArrayDeque<>();

        // students.addLast("Rahul");
        // students.addLast("Priya");

        // students.addFirst("Aman");
        // students.offerLast("suman");
        // students.push("riya");  

        // System.out.println(students);



        //   Vector<String> students = new Vector<>();

        // students.add("Rahul");
        // students.add("Priya");
        // students.add("Amit");

        // System.out.println(students);
    

//         Vector<Integer> numbers = new Vector<>(5);

// System.out.println(numbers.size());
// System.out.println(numbers.capacity());

// numbers.add(10);
// numbers.add(20);

// System.out.println(numbers.size());
// System.out.println(numbers.capacity());



  // Vector<String> students = new Vector<>();

  //       // Adding
  //       students.add("Rahul");
  //       students.add("Priya");
  //       students.add("Amit");

  //       // Accessing
  //       System.out.println(students.get(1));

  //       // Updating
  //       students.set(1, "Neha");

  //       // Removing
  //       students.remove("Amit");

  //       // Legacy methods
  //       students.addElement("Karan");

  //       System.out.println(students.firstElement());
  //       System.out.println(students.lastElement());

  //       System.out.println(students);
  //       System.out.println("Size: " + students.size());
  //       System.out.println("Capacity: " + students.capacity());



        // HashSet<Integer> numbers = new HashSet<>();

        // numbers.add(10);
        // numbers.add(20);
        // numbers.add(30);
        // numbers.add(10);
        // numbers.add(20);

        // System.out.println(numbers);


//          HashSet<String> students = new HashSet<>();

//         // Add elements
//         students.add("Rahul");
//         students.add("Priya");
//         students.add("Amit");
//         students.add("Rahul");

//         // Check element
//         System.out.println(students.contains("Priya"));

//         // Remove element
//         students.remove("Amit");

//         // Size
//         System.out.println(students.size());

//         // Print
//         System.out.println(students);

//         String name = "Rahul";

// System.out.println(name.hashCode());


// String a = new String("Rahul");
// String b = new String("Rahul");

// System.out.println(a == b);
// System.out.println(a.equals(b));
// System.out.println(a.hashCode() == b.hashCode());




    }
 }