package Store;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {
    
    public static void main(String args []) {
        Scanner sc = new Scanner(System.in);
        StoreCart storeCart = new StoreCart();

        System.out.println("Enter number of products");
        int n =  sc.nextInt();
        sc.nextLine();

        System.out.println("Enter product prices");
        for(int i = 0; i< n; i++) {
            double price =  sc.nextDouble();
            storeCart.addProductPrice(price);
        }

        System.out.println("Enter the price to search");
        Double searchProduct = sc.nextDouble();
        ArrayList<Double> result = storeCart.findPricesAboveAmount(searchProduct);

        if (result.isEmpty()) {
            System.out.println("Product not found");
        }
        else{
            System.out.println("Product prices above the specified amount");
            for(Double d : result) {
                System.out.println(d);
            }
        }
        sc.close();
    }
}
