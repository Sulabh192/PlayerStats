package com.example.PlayerStats;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
class PlayerMetricsTests {
    @Test void calculatesPer90() {
        Player p = new Player("Test","Club","Country","Forward","Demo",2,3,1,180);
        assertEquals(1.5,p.getGoalsPer90(),0.00001);
        assertEquals(0.5,p.getAssistsPer90(),0.00001);
    }
    @Test void handlesZeroMinutes() {
        Player p = new Player("Test","Club","Country","Forward","Demo",0,0,0,0);
        assertEquals(0.0,p.getGoalsPer90(),0.00001);
    }
}
