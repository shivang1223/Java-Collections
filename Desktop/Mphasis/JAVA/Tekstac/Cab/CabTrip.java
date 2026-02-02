package Cab;

import java.util.ArrayList;

public class CabTrip {
    private ArrayList<Double> distanceList = new ArrayList<>();

    public void addTripDistance(double distance) {
        distanceList.add(distance);
    }

    public ArrayList<Double> findTripsAboveDistance(double distance) {
        ArrayList<Double> resultList = new ArrayList<>();
        for(Double d : distanceList) {
            if (d > distance) {
                resultList.add(d);
            }
        }
        return resultList;
    }
}
