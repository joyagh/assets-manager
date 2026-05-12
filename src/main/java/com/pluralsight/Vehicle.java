package com.pluralsight;

public class Vehicle extends Asset {

    private String makeModel;
    private int year;
    private int odometer;

    // constructor
    public Vehicle(String description, String dateAcquired, double originalCost,
                   String makeModel, int year, int odometer) {

        super(description, dateAcquired, originalCost);

        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    // getters and setters
    public String getMakeModel() {
        return this.makeModel;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public int getYear() {
        return this.year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getOdometer() {
        return this.odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

    // override getValue
    @Override
    public double getValue() {

        int age = 2026 - this.year;

        double value = this.getOriginalCost();

        // depreciation based on age
        if (age <= 3) {
            value = value - (value * (.03 * age));

        } else if (age <= 6) {
            value = value - (value * (.06 * age));

        } else if (age <= 10) {
            value = value - (value * (.08 * age));

        } else {
            value = 1000.00;
        }

        // reduce value for mileage
        if (this.odometer > 100000) {

            // Honda and Toyota exception
            if (!(this.makeModel.contains("Honda")
                    || this.makeModel.contains("Toyota"))) {

                value = value - (value * .25);
            }
        }

        return value;
    }
}