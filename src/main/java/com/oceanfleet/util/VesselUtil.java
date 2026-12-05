package com.oceanfleet.util;

import com.oceanfleet.model.Vessel;
import java.util.ArrayList;
import java.util.List;

/**
 * UC2-UC4: Handles vessel storage, ID-based searching, and speed comparison.
 * Keeping these operations here separates business logic from console input.
 */
public class VesselUtil {

    // A List can grow as vessels are added and preserves their insertion order.
    private List<Vessel> vesselList = new ArrayList<>();

    /** Returns the list currently used to store vessel records. */
    public List<Vessel> getVesselList() {
        return vesselList;
    }

    /** Replaces the current list with the supplied list of vessels. */
    public void setVesselList(List<Vessel> vesselList) {
        this.vesselList = vesselList;
    }

    /** UC2: Adds a new vessel object to the list. */
    public void addVesselPerformance(Vessel vessel) {
        vesselList.add(vessel);
    }

    /**
     * UC3: Searches for the first vessel with the requested ID.
     * String.equals performs the case-sensitive comparison required by the task.
     * Returns null when no matching ID exists.
     */
    public Vessel getVesselById(String vesselId) {
        for (Vessel vessel : vesselList) {
            if (vessel.getVesselId().equals(vesselId)) {
                return vessel;
            }
        }
        return null;
    }

    /**
     * UC4: Returns every vessel whose average speed is the maximum.
     * A single traversal is enough; the result is empty for an empty list.
     */
    public List<Vessel> getHighPerformanceVessels() {
        List<Vessel> fastest = new ArrayList<>();

        // Start below every possible finite speed so the first vessel wins.
        double highestSpeed = Double.NEGATIVE_INFINITY;

        for (Vessel vessel : vesselList) {
            double speed = vessel.getAverageSpeed();

            if (speed > highestSpeed) {
                // A new maximum replaces the previously collected vessels.
                highestSpeed = speed;
                fastest.clear();
                fastest.add(vessel);
            } else if (Double.compare(speed, highestSpeed) == 0) {
                // Tied maximum: retain both (or all) of the fastest vessels.
                fastest.add(vessel);
            }
        }
        return fastest;
    }
}
