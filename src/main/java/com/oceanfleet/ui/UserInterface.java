package com.oceanfleet.ui;

import com.oceanfleet.model.Vessel;
import com.oceanfleet.util.VesselUtil;
import java.util.Scanner;

/**
 * UC5-UC6: Provides the console-based interaction for OceanFleet.
 * It reads inputs and displays results, while VesselUtil handles operations.
 */
public class UserInterface {

    /** Entry point: executes the assignment's input-search-report workflow. */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        VesselUtil vesselUtil = new VesselUtil();

        // First, read how many vessel records the user wants to enter.
        System.out.println("Enter the number of vessels to be added");
        int count = Integer.parseInt(input.nextLine());
        System.out.println("Enter vessel details");

        for (int index = 0; index < count; index++) {
            // Expected input: vesselId:vesselName:averageSpeed:vesselType
            String[] fields = input.nextLine().split(":", -1);

            // Convert text to a Vessel; speed must be parsed as a double.
            Vessel vessel = new Vessel(
                    fields[0], fields[1], Double.parseDouble(fields[2]), fields[3]);
            vesselUtil.addVesselPerformance(vessel);
        }

        // Look up one vessel using its case-sensitive ID.
        System.out.println("Enter the Vessel Id to check speed");
        String searchId = input.nextLine();
        Vessel result = vesselUtil.getVesselById(searchId);

        if (result == null) {
            System.out.println("Vessel Id " + searchId + " not found.");
        } else {
            printVessel(result);
        }

        // Display every vessel tied for the highest average speed.
        System.out.println("High performance vessels are");
        for (Vessel vessel : vesselUtil.getHighPerformanceVessels()) {
            printVessel(vessel);
        }
    }

    /** Prints one vessel in the exact format required by the assignment. */
    private static void printVessel(Vessel vessel) {
        System.out.println(vessel.getVesselId() + " | " + vessel.getVesselName()
                + " | " + vessel.getVesselType() + " | "
                + vessel.getAverageSpeed() + " knots");
    }
}
