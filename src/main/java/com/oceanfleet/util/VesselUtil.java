
    /**
     * Searches for a vessel using its unique vessel ID.
     *
     * The search is case-sensitive and uses a linear search
     * to check each vessel stored in the list.
     *
     * @param vesselId the ID of the vessel to be searched
     * @return the matching Vessel object, or null if not found
     */
    public Vessel getVesselById(String vesselId) {

        // Traverse the list to examine each stored vessel.
        for (Vessel vessel : vesselList) {

            // Compare vessel IDs using case-sensitive matching.
            if (vessel.getVesselId().equals(vesselId)) {
                return vessel;
            }
        }

        // Return null when no vessel matches the given ID.
        return null;
    }
