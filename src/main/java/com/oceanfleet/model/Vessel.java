package com.oceanfleet.model;

/**
 * UC1: Represents a vessel and its performance information.
 *
 * The fields are private to demonstrate encapsulation. Other classes access
 * them through the public getters and setters.
 */
public class Vessel {

    // Each vessel has an ID, name, average speed (in knots), and type.
    private String vesselId;
    private String vesselName;
    private double averageSpeed;
    private String vesselType;

    /** Creates an empty vessel; its details can be assigned using setters. */
    public Vessel() {
    }

    /** Creates a vessel with all four values supplied at once. */
    public Vessel(String vesselId, String vesselName, double averageSpeed, String vesselType) {
        this.vesselId = vesselId;
        this.vesselName = vesselName;
        this.averageSpeed = averageSpeed;
        this.vesselType = vesselType;
    }

    // Getter and setter for the unique vessel ID.
    public String getVesselId() {
        return vesselId;
    }

    public void setVesselId(String vesselId) {
        this.vesselId = vesselId;
    }

    // Getter and setter for the vessel's name.
    public String getVesselName() {
        return vesselName;
    }

    public void setVesselName(String vesselName) {
        this.vesselName = vesselName;
    }

    // Getter and setter for average speed, measured in knots.
    public double getAverageSpeed() {
        return averageSpeed;
    }

    public void setAverageSpeed(double averageSpeed) {
        this.averageSpeed = averageSpeed;
    }

    // Getter and setter for vessel category, such as Cargo or Tanker.
    public String getVesselType() {
        return vesselType;
    }

    public void setVesselType(String vesselType) {
        this.vesselType = vesselType;
    }
}
