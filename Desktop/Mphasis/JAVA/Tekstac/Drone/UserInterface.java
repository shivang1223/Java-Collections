package Drone;

import java.util.Map;
import java.util.Scanner;

public class UserInterface {
    public static void main(String args []) {
        Scanner sc = new Scanner(System.in);
        DroneDelivery droneDelivery = new DroneDelivery();

        System.out.println("Enter number of drone deliveries to be added");
        int n = sc.nextInt();
        sc.nextLine();
        
        System.out.println("Enter the drone delivery details (Drone Id:Distance)");;
        for(int i = 0;  i < n ; i++) {
            String input = sc.nextLine();
            String[] data = input.split(":");
            String droneId = data[0];
            double distance = Double.parseDouble(data[1]);
            droneDelivery.addDeliveryDetails(droneId, distance);
        }
        System.out.println("Enter the distance to search the drone deliveries");
        double searchDistance = sc.nextDouble();

        Map<String, Double> result = droneDelivery.findDeliveriesAboveSpecifiedDistance(searchDistance);
        if(result.isEmpty()) {
            System.out.println("No drone deleviery found");
        }
        else {
            System.out.println("Drone Deliveries above the specified distance");
            for(Map.Entry<String, Double> entry : result.entrySet()) {
                System.out.println("Drone Id: " + entry.getKey() + ", Distance: " + entry.getValue());
            }
        }
        sc.close();;
    }
    
}
