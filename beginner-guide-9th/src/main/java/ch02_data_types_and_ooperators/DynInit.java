package ch02_data_types_and_ooperators;

// Demonstrate dynamic initialization
public class DynInit {
    public static void main(String[] args){
        double radius = 4, height = 5;

        // dynamically initialization volume
        double volumen = 3.1416 * radius * height;
        System.out.println("The volume is " + volumen + " feet away. ");
    }
}
