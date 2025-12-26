package ch01_fundamentals;

/**
 * Mastery challenge: understanding the entry point
 * Professional note: java is case-sensitive. 'String' is not 'string'
 */
public class ExampleArgs {
    public static void main(String[] args){
        System.out.println("Checking project configuration...");

        //I'm using th 'if' statement to check the array size.
        //If the length is zero, the user provided no input
        if(args.length > 0){
            System.out.println("Argument received: " + args[0]);
        } else {
            System.out.println("No argument found. This is the default behavior.");
        }
    }
}
