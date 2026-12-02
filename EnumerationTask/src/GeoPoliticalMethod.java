import java.util.Scanner;

public class GeoPoliticalMethod {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter Your State :");
        String state = input.nextLine();

        GeoPoliticalZone zone = GeoPoliticalZone.fromState(state);

        System.out.println("The Geo Political Zone is " + zone);

    }

}