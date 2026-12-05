
package com.oceanfleet.util;

import java.util.ArrayList;
import java.util.List;

import com.oceanfleet.model.Vessel;

/**
 * Utility class responsible for managing vessel records.
 *
 * UC2 implements the storage of vessel objects using
 * the Java Collections Framework.
 */
public class VesselUtil {

    // Stores vessel objects in insertion order.
    private List<Vessel> vesselList;

    /**
     * Initializes an empty list to store vessel records.
     */
    public VesselUtil() {
        this.vesselList = new ArrayList<>();
    }

    /**
     * Returns a copy of the stored vessel records.
     *
     * @return list containing the vessel records
     */
    public List<Vessel> getVesselList() {
        return new ArrayList<>(vesselList);
    }

    /**
     * Replaces the existing vessel list with a copy
     * of the provided list.
     *
     * @param vesselList list of vessel records
     */
    public void setVesselList(List<Vessel> vesselList) {
        this.vesselList = new ArrayList<>(vesselList);
    }

    /**
     * Adds a vessel object to the vessel list.
     *
     * @param vessel vessel object to be stored
     */
    public void addVesselPerformance(Vessel vessel) {
        vesselList.add(vessel);
    }
}
