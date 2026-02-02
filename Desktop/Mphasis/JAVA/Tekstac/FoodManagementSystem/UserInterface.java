package FoodManagementSystem; 
import java.util.Map;
import java.util.Scanner;


public class UserInterface {
    public static void main(String args []) {
        Scanner sc = new Scanner(System.in);
        FoodOrder foodOrder = new FoodOrder();

        System.out.println("Enter the number of food to be added: ");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter the Food order details (Order Id:orderAmount)");
        for(int i = 0; i < n; i++) {
            String input = sc.nextLine();
            String[] data = input.split(":");
            String orderId = data[0];
            double amount = Double.parseDouble(data[1]);
            foodOrder.addOrderDetails(orderId, amount);
        }

        System.out.println("Enter the amount to search the food orders");
        double searchAmount = sc.nextDouble();

        Map<String, Double> result = foodOrder.findOrdersAboveSpecifiedAmount(searchAmount);
        
        if(result.isEmpty()) {
            System.out.println("No food orders found");
        }
        else {
            System.out.println("Food orders above the specified amout");
            for(Map.Entry<String, Double> entry : result.entrySet()) {
                System.out.println("OrderId:" + entry.getKey() + ":" + ", Order Amount" + entry.getValue());
            }
        }
        sc.close();
    }

}