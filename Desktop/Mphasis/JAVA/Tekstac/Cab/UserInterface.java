package Cab;
import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {
    public static void main(String args []) {
        Scanner sc = new Scanner(System.in);
        CabTrip cabTrip = new CabTrip();

        System.out.println("Enter number of cab trips");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter the trip distance");
        for(int i =  0; i < n;  i++){
            double distance = sc.nextDouble();
            cabTrip.addTripDistance(distance);
        }
        System.out.println("Enter the distance to search");
        double searchDistance = sc.nextDouble();
        ArrayList<Double> result = cabTrip.findTripsAboveDistance(searchDistance);

        if(result.isEmpty()) {
            System.out.println("No trips found");
        }
        else{
            System.out.println("Trip distances above the specified distance");
            for(Double d : result) {
                System.out.println(d);
            }
        }
        sc.close();
    }
}
