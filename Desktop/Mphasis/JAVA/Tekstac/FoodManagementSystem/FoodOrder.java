package FoodManagementSystem; 
import java.util.HashMap;
import java.util.Map;

public class FoodOrder {
    private Map<String, Double> orderMap = new HashMap<>();

    //Requirement 1
    public void addOrderDetails(String orderId, double orderAmount) {
        orderMap.put(orderId, orderAmount);
    }

    // Requirement 2
    public Map<String, Double> findOrdersAboveSpecifiedAmount(double amount) {
        Map<String, Double> resultMap = new HashMap<>();

        for(Map.Entry<String, Double> entry : orderMap.entrySet()) {
            if(entry.getValue() > amount) {
                resultMap.put(entry.getKey(), entry.getValue());
            }
        }
        return resultMap;
    }

}