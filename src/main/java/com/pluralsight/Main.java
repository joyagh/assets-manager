package com.pluralsight;

import java.util.ArrayList;

public class Program {

    public static void main(String[] args) {

        ArrayList<Asset> assets = new ArrayList<>();

        loadAssets(assets);

        displayAssets(assets);
    }

    // loads assets into ArrayList
    public static void loadAssets(ArrayList<Asset> assets) {

        assets.add(new House(
                "My house",
                "01-15-2020",
                250000.00,
                "123 Main Street",
                1,
                2000,
                5000
        ));

        assets.add(new House(
                "Vacation home",
                "06-20-2022",
                175000.00,
                "456 Beach Drive",
                2,
                1500,
                3000
        ));

        assets.add(new Vehicle(
                "My car",
                "03-10-2021",
                28000.00,
                "Toyota Camry",
                2021,
                65000
        ));

        assets.add(new Vehicle(
                "Tom's truck",
                "08-12-2017",
                35000.00,
                "Ford F-150",
                2017,
                140000
        ));
    }

    // displays assets
    public static void displayAssets(ArrayList<Asset> assets) {

        for (Asset asset : assets) {

            String message = "";

            message = "Description: " + asset.getDescription()
                    + " | Date Acquired: " + asset.getDateAcquired()
                    + " | Original Cost: $"
                    + String.format("%.2f", asset.getOriginalCost())
                    + " | Value: $"
                    + String.format("%.2f", asset.getValue());

            // if asset is a house
            if (asset instanceof House) {

                House house = (House) asset;

                message = message
                        + " | Address: "
                        + house.getAddress();

            }

            // if asset is a vehicle
            else if (asset instanceof Vehicle) {

                Vehicle vehicle = (Vehicle) asset;

                message = message
                        + " | Vehicle: "
                        + vehicle.getYear()
                        + " "
                        + vehicle.getMakeModel();
            }

            System.out.println(message);
        }
    }
}
