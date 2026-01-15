/*
Name: Aditi Konde
Task 1: Java Environment Setup & First Executable Program

Description:
- Demonstrates a basic Java class structure
- Accepts command-line arguments
- Compiles using javac and runs using java
- Follows proper formatting and commenting standards
*/

class Hello {

    public static void main(String[] args) {

        // Check if command-line argument is provided
        if (args.length == 0) {
            System.out.println("Please provide the day as a command-line argument.");
            return;
        }

        // Read command-line argument
        String day = args[0];

        // Display output
        System.out.println("Today is " + day);
    }
}
