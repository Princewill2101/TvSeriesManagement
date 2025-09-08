/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SeriesTest {

    private Series series;
    private SeriesModel testSeries;

    @BeforeEach
    void setUp() {
        series = new Series();
        testSeries = new SeriesModel("S001", "Breaking Java", "16", "10");
        series.getSeriesList().add(testSeries);
    }

    @Test
    void testIsValidAgeRestriction_ValidValues() {
        assertTrue(series.isValidAgeRestriction("2"));
        assertTrue(series.isValidAgeRestriction("10"));
        assertTrue(series.isValidAgeRestriction("18"));
    }

    @Test
    void testIsValidAgeRestriction_InvalidValues() {
        assertFalse(series.isValidAgeRestriction("1"));   // below range
        assertFalse(series.isValidAgeRestriction("19"));  // above range
        assertFalse(series.isValidAgeRestriction("abc")); // not a number
    }

    @Test
    void testSearchSeries_Found() {
        SeriesModel found = series.searchSeries("S001");
        assertNotNull(found);
        assertEquals("Breaking Java", found.seriesName);
    }

    @Test
    void testSearchSeries_NotFound() {
        SeriesModel found = series.searchSeries("S999");
        assertNull(found);
    }

    @Test
    void testUpdateSeries_Found() {
        boolean updated = series.updateSeries("S001");
        // Normally interactive, but we’re testing method logic
        assertTrue(updated);
    }

    @Test
    void testUpdateSeries_NotFound() {
        boolean updated = series.updateSeries("S999");
        assertFalse(updated);
    }

    @Test
    void testDeleteSeries_Found() {
        boolean deleted = series.deleteSeries("S001");
        assertTrue(deleted);
        assertTrue(series.getSeriesList().isEmpty());
    }

    @Test
    void testDeleteSeries_NotFound() {
        boolean deleted = series.deleteSeries("S999");
        assertFalse(deleted);
        assertFalse(series.getSeriesList().isEmpty());
    }
}
