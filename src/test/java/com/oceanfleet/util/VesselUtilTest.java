package com.oceanfleet.util;

import com.oceanfleet.model.Vessel;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/** Tests the main requirements of VesselUtil using JUnit 5. */
class VesselUtilTest {

    /** Verifies adding a vessel, exact ID matching, and missing IDs. */
    @Test
    void canStoreAndRetrieveVessel() {
        VesselUtil util = new VesselUtil();
        Vessel vessel = new Vessel("V001", "Sea King", 25.5, "Cargo");
        util.addVesselPerformance(vessel);

        assertSame(vessel, util.getVesselById("V001"));
        assertNull(util.getVesselById("v001")); // IDs are case-sensitive.
        assertNull(util.getVesselById("V999")); // Unknown ID returns null.
    }

    /** Verifies that all equally fastest vessels are returned in list order. */
    @Test
    void returnsAllVesselsTiedAtMaximumSpeed() {
        VesselUtil util = new VesselUtil();
        util.addVesselPerformance(new Vessel("V001", "Sea King", 25.5, "Cargo"));
        util.addVesselPerformance(new Vessel("V002", "Ocean Star", 18.0, "Tanker"));
        util.addVesselPerformance(new Vessel("V003", "Wave Rider", 25.5, "Cruise"));

        List<Vessel> fastest = util.getHighPerformanceVessels();
        assertEquals(2, fastest.size());
        assertEquals("V001", fastest.get(0).getVesselId());
        assertEquals("V003", fastest.get(1).getVesselId());
    }

    /** Verifies that an empty collection produces an empty result, not an error. */
    @Test
    void emptyListHasNoHighPerformanceVessels() {
        assertTrue(new VesselUtil().getHighPerformanceVessels().isEmpty());
    }
}
