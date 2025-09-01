/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import java.util.ArrayList;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Princewell Mbabie
 */
public class SeriesTest {
    
    public SeriesTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of captureSeries method, of class Series.
     */
    @Test
    public void testCaptureSeries() {
        System.out.println("captureSeries");
        Series instance = new Series();
        instance.captureSeries();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of isValidAgeRestriction method, of class Series.
     */
    @Test
    public void testIsValidAgeRestriction() {
        System.out.println("isValidAgeRestriction");
        String age = "";
        Series instance = new Series();
        boolean expResult = false;
        boolean result = instance.isValidAgeRestriction(age);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of searchSeries method, of class Series.
     */
    @Test
    public void testSearchSeries_String() {
        System.out.println("searchSeries");
        String seriesId = "";
        Series instance = new Series();
        SeriesModel expResult = null;
        SeriesModel result = instance.searchSeries(seriesId);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of searchSeries method, of class Series.
     */
    @Test
    public void testSearchSeries_0args() {
        System.out.println("searchSeries");
        Series instance = new Series();
        instance.searchSeries();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of updateSeries method, of class Series.
     */
    @Test
    public void testUpdateSeries() {
        System.out.println("updateSeries");
        String seriesId = "";
        Series instance = new Series();
        boolean expResult = false;
        boolean result = instance.updateSeries(seriesId);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of deleteSeries method, of class Series.
     */
    @Test
    public void testDeleteSeries_String() {
        System.out.println("deleteSeries");
        String seriesId = "";
        Series instance = new Series();
        boolean expResult = false;
        boolean result = instance.deleteSeries(seriesId);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of deleteSeries method, of class Series.
     */
    @Test
    public void testDeleteSeries_0args() {
        System.out.println("deleteSeries");
        Series instance = new Series();
        instance.deleteSeries();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of seriesReport method, of class Series.
     */
    @Test
    public void testSeriesReport() {
        System.out.println("seriesReport");
        Series instance = new Series();
        instance.seriesReport();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of exitSeriesApplication method, of class Series.
     */
    @Test
    public void testExitSeriesApplication() {
        System.out.println("exitSeriesApplication");
        Series instance = new Series();
        instance.exitSeriesApplication();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayMenu method, of class Series.
     */
    @Test
    public void testDisplayMenu() {
        System.out.println("displayMenu");
        Series instance = new Series();
        instance.displayMenu();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of runApplication method, of class Series.
     */
    @Test
    public void testRunApplication() {
        System.out.println("runApplication");
        Series instance = new Series();
        instance.runApplication();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getSeriesList method, of class Series.
     */
    @Test
    public void testGetSeriesList() {
        System.out.println("getSeriesList");
        Series instance = new Series();
        ArrayList<SeriesModel> expResult = null;
        ArrayList<SeriesModel> result = instance.getSeriesList();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
