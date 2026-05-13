package com.pluralsight;

public class House extends Asset {

    protected String address;
    protected int condition;
    protected int squareFoot;
    protected int lotSize;


    public House(String description, String dateAcquired, double originalCost) {
        super(description, dateAcquired, originalCost);
    }
    //Special getters and setters
    public double getValue(double value){
        return value; //this will change later.
    }


    // Default getters and setters
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getCondition() {
        return condition;
    }

    public void setCondition(int condition) {
        this.condition = condition;
    }

    public int getSquareFoot() {
        return squareFoot;
    }

    public void setSquareFoot(int squareFoot) {
        this.squareFoot = squareFoot;
    }

    public int getLotSize() {
        return lotSize;
    }

    public void setLotSize(int lotSize) {
        this.lotSize = lotSize;
    }
}
