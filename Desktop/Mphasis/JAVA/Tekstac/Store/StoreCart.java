package Store;

import java.util.ArrayList;

public class StoreCart {
    private ArrayList<Double> priceList = new ArrayList<>();
    
    public void addProductPrice(double price) {
        priceList.add(price);
    }
    public ArrayList<Double> findPricesAboveAmount(double price) {
        ArrayList<Double> resultList = new ArrayList<>();
        for(Double d : priceList) {
            if(d > price) {
                resultList.add(d);
            }
        }
        return resultList;
    }
}
