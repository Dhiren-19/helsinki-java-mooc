import java.util.Scanner;

public class P1{
    public void part1(String[] args){
        //Getting started with the course
        System.out.println("Welcome to the course."); //prints on new line Welcome to the course
    }
    public void part2(String[] args1){
        //printing exercise
        System.out.println("Once upon a time there was a dinosaur."); 
    }
    public void part3(String[] args2){
        /* Reading input exercise
        Scanner sc = new Scanner(System.in); 
        We can use the scanner tool, is used to read input
        String message = scanner.nextline(); Reads the string by the users, and assigns it
                                            to the variable named message.
        System.out.println(message); prints the message byt the user*/

        //Question
        Scanner scanner = new Scanner(System.in);
        System.out.println("Write a message: ");
        String message = scanner.nextLine();

        System.out.println(message);
        scanner.close();

        //Concatenation
        System.out.println("Hello"+"World");

        System.out.println(message + "...and the universe");

        String start = "My name is";
        String end = ", James Bond";
        System.out.println(start+"Bond"+end);

    }
    public void part4(String[] args3){
        //Variables
        String text = "Contains text, string";
        int integer = 123;
        double floatingpoint = 3.1415;
        boolean tof = true;

        System.out.println("Text variable (String): "+ text);
        System.out.println("Integer variable: "+integer);
        System.out.println("Double variable, floating point: "+floatingpoint);
        System.out.println("Boolean: "+ tof);
        
    }

}
