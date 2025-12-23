package com.sample.rcp.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

/**
 * Unit tests for the Sample model class.
 */
class SampleTest {
    
    private Sample sample1;
    private Sample sample2;
    private Sample sample3;
    
    @BeforeEach
    void setUp() {
        sample1 = new Sample("Test Sample", LocalDate.of(2024, 1, 15), "Test description");
        sample2 = new Sample("Another Sample", LocalDate.of(2024, 2, 20), "Another description");
        sample3 = new Sample();
    }
    
    @Test
    void testDefaultConstructor() {
        assertNotNull(sample3);
        assertNotNull(sample3.getId());
        assertTrue(sample3.getId().length() > 0);
    }
    
    @Test
    void testParameterizedConstructor() {
        assertEquals("Test Sample", sample1.getName());
        assertEquals(LocalDate.of(2024, 1, 15), sample1.getDate());
        assertEquals("Test description", sample1.getDescription());
        assertNotNull(sample1.getId());
    }
    
    @Test
    void testGettersAndSetters() {
        Sample sample = new Sample();
        String testId = "test-id-123";
        String testName = "New Name";
        LocalDate testDate = LocalDate.of(2024, 3, 10);
        String testDescription = "New Description";
        
        sample.setId(testId);
        sample.setName(testName);
        sample.setDate(testDate);
        sample.setDescription(testDescription);
        
        assertEquals(testId, sample.getId());
        assertEquals(testName, sample.getName());
        assertEquals(testDate, sample.getDate());
        assertEquals(testDescription, sample.getDescription());
    }
    
    @Test
    void testEqualsWithSameId() {
        String sameId = "same-id";
        sample1.setId(sameId);
        sample2.setId(sameId);
        
        assertEquals(sample1, sample2);
    }
    
    @Test
    void testEqualsWithDifferentId() {
        assertNotEquals(sample1, sample2);
    }
    
    @Test
    void testEqualsWithNull() {
        assertNotEquals(sample1, null);
    }
    
    @Test
    void testEqualsWithDifferentClass() {
        assertNotEquals(sample1, "not a sample");
    }
    
    @Test
    void testEqualsWithSelf() {
        assertEquals(sample1, sample1);
    }
    
    @Test
    void testHashCode() {
        String sameId = "same-id";
        sample1.setId(sameId);
        sample2.setId(sameId);
        
        assertEquals(sample1.hashCode(), sample2.hashCode());
    }
    
    @Test
    void testHashCodeWithDifferentId() {
        assertNotEquals(sample1.hashCode(), sample2.hashCode());
    }
    
    @Test
    void testNullName() {
        sample1.setName(null);
        assertNull(sample1.getName());
    }
    
    @Test
    void testNullDate() {
        sample1.setDate(null);
        assertNull(sample1.getDate());
    }
    
    @Test
    void testNullDescription() {
        sample1.setDescription(null);
        assertNull(sample1.getDescription());
    }
}

