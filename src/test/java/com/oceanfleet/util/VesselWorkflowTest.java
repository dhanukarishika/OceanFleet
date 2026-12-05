
package com.oceanfleet.util;

import com.oceanfleet.model.Vessel;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the integration of vessel data and utility operations.
 */
public class VesselWorkflowTest {

    /**
     * Verifies that a vessel can be stored and retrieved.
     */
    @Test
    void shouldStoreAndRetrieveVessel() {
        VesselUtil util = new VesselUtil();

        util.addVesselPerformance(
                new Vessel("V001", "Sea King", 25.5, "Cargo"));

        assertEquals(
                "Sea King",
                util.getVesselById("V001").getVesselName()
        );
    }

    /**
     * Verifies that vessel ID searches are case-sensitive.
     */
    @Test
    void shouldReturnNullForMissingVessel() {
        VesselUtil util = new VesselUtil();

        util.addVesselPerformance(
                new Vessel("V001", "Sea King", 25.5, "Cargo"));

        assertNull(util.getVesselById("v001"));
        assertNull(util.getVesselById("V999"));
    }

    /**
     * Verifies that all vessels tied for maximum speed
     * are included in the result.
     */
    @Test
    void shouldReturnAllHighestSpeedVessels() {
        VesselUtil util = new VesselUtil();

        util.addVesselPerformance(
                new Vessel("V001", "Sea King", 25.5, "Cargo"));

        util.addVesselPerformance(
                new Vessel("V002", "Ocean Star", 18.0, "Tanker"));

        util.addVesselPerformance(
                new Vessel("V003", "Wave Rider", 25.5, "Cruise"));

        List<Vessel> result = util.getHighPerformanceVessels();

        assertEquals(2, result.size());
        assertEquals("V001", result.get(0).getVesselId());
        assertEquals("V003", result.get(1).getVesselId());
    }
}
