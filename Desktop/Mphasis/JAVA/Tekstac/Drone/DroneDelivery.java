package Drone;

import java.util.HashMap;
import java.util.Map;

public class DroneDelivery {
    private Map<String, Double> deliveryMap = new HashMap<>();

    //Requirement 1
    public void addDeliveryDetails(String droneId, double distance) {
        deliveryMap.put(droneId, distance);
    }

    //Requirement 2
    public Map<String, Double> findDeliveriesAboveSpecifiedDistance(double distance) {
        Map<String, Double> resultMap = new HashMap<>();

        for(Map.Entry<String, Double> entry : deliveryMap.entrySet()) {
            if(entry.getValue() > distance) {
                resultMap.put(entry.getKey(), entry.getValue());
            }
        }
        return resultMap;
    }

}
