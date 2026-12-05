
package com.oceanfleet.util;

import com.oceanfleet.model.Vessel;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages vessel performance records using a List.
 * Provides operations for storing and retrieving vessels.
 */
public class VesselUtil {

    // Stores the vessel objects.
    private List<Vessel> vesselList;

    /**
     * Creates an empty vessel collection.
     */
    public VesselUtil() {
        vesselList = new ArrayList<>();
    }

    /**
     * Returns a copy of the stored vessel list.
     *
     * @return a list containing the vessel records
     */
    public List<Vessel> getVesselList() {
        return new ArrayList<>(vesselList);
    }

    /**
     * Replaces the existing vessel collection.
     *
     * @param vesselList the list of vessel records
     */
    public void setVesselList(List<Vessel> vesselList) {
        this.vesselList = new ArrayList<>(vesselList);
    }

    /**
     * Adds a vessel to the collection.
     *
     * @param vessel the vessel to be stored
     */
    public void addVesselPerformance(Vessel vessel) {
        vesselList.add(vessel);
    }

    /**
     * Retrieves a vessel using its case-sensitive ID.
     *
     * @param vesselId ID of the requested vessel
     * @return the matching vessel, or null if not found
     */
    public Vessel getVesselById(String vesselId) {

        for (Vessel vessel : vesselList) {

            // Search using exact case-sensitive matching.
            if (vessel.getVesselId().equals(vesselId)) {
                return vessel;
            }
        }

        // No vessel exists with the supplied ID.
        return null;
    }
}
