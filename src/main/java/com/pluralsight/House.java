package com.pluralsight;

public class House extends Asset {

    private String address;
    private int condition;
    private int squareFoot;
    private int lotSize;

    // constructor
    public House(String description, String dateAcquired, double originalCost,
                 String address, int condition, int squareFoot, int lotSize) {

        super(description, dateAcquired, originalCost);

        this.address = address;
        this.condition = condition;
        this.squareFoot = squareFoot;
        this.lotSize = lotSize;
    }

    // getters and setters
    public String getAddress() {
        return this.address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getCondition() {
        return this.condition;
    }

    public void setCondition(int condition) {
        this.condition = condition;
    }

    public int getSquareFoot() {
        return this.squareFoot;
    }

    public void setSquareFoot(int squareFoot) {
        this.squareFoot = squareFoot;
    }

    public int getLotSize() {
        return this.lotSize;
    }

    public void setLotSize(int lotSize) {
        this.lotSize = lotSize;
    }

    // override getValue
    @Override
    public double getValue() {

        double pricePerSquareFoot;

        if (this.condition == 1) {
            pricePerSquareFoot = 180.00;

        } else if (this.condition == 2) {
            pricePerSquareFoot = 130.00;

        } else if (this.condition == 3) {
            pricePerSquareFoot = 90.00;

        } else {
            pricePerSquareFoot = 80.00;
        }

        return (this.squareFoot * pricePerSquareFoot)
                + (this.lotSize * .25);
    }
}
