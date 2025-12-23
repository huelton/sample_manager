package com.sample.rcp.service;

import com.sample.rcp.model.Sample;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Unit tests for the SampleService class.
 */
class SampleServiceTest {
    
    private SampleService service;
    
    @BeforeEach
    void setUp() {
        // Reset singleton instance for testing
        service = SampleService.getInstance();
        // Clear existing data by getting all and removing them
        List<Sample> existing = service.getAllSamples();
        for (Sample sample : existing) {
            service.deleteSample(sample.getId());
        }
        // Reinitialize default data
        service.addSample(new Sample("Sample A", LocalDate.now().minusDays(5), "Initial test record"));
        service.addSample(new Sample("Sample B", LocalDate.now().minusDays(3), "Second example record"));
        service.addSample(new Sample("Sample C", LocalDate.now(), "Third record"));
    }
    
    @Test
    void testGetInstance() {
        SampleService instance1 = SampleService.getInstance();
        SampleService instance2 = SampleService.getInstance();
        
        assertNotNull(instance1);
        assertNotNull(instance2);
        assertSame(instance1, instance2);
    }
    
    @Test
    void testGetAllSamples() {
        List<Sample> samples = service.getAllSamples();
        
        assertNotNull(samples);
        assertTrue(samples.size() >= 3);
    }
    
    @Test
    void testGetAllSamplesReturnsCopy() {
        List<Sample> samples1 = service.getAllSamples();
        List<Sample> samples2 = service.getAllSamples();
        
        assertNotSame(samples1, samples2);
    }
    
    @Test
    void testAddSample() {
        int initialSize = service.getAllSamples().size();
        Sample newSample = new Sample("New Sample", LocalDate.now(), "New description");
        
        service.addSample(newSample);
        
        List<Sample> samples = service.getAllSamples();
        assertEquals(initialSize + 1, samples.size());
        assertTrue(samples.contains(newSample));
    }
    
    @Test
    void testAddNullSample() {
        int initialSize = service.getAllSamples().size();
        
        service.addSample(null);
        
        List<Sample> samples = service.getAllSamples();
        assertEquals(initialSize, samples.size());
    }
    
    @Test
    void testUpdateSample() {
        List<Sample> samples = service.getAllSamples();
        Sample sampleToUpdate = samples.get(0);
        String originalId = sampleToUpdate.getId();
        String newName = "Updated Name";
        LocalDate newDate = LocalDate.of(2024, 12, 25);
        String newDescription = "Updated Description";
        
        Sample updated = new Sample(newName, newDate, newDescription);
        updated.setId(originalId);
        
        service.updateSample(updated);
        
        Optional<Sample> result = service.getSampleById(originalId);
        assertTrue(result.isPresent());
        assertEquals(newName, result.get().getName());
        assertEquals(newDate, result.get().getDate());
        assertEquals(newDescription, result.get().getDescription());
    }
    
    @Test
    void testUpdateSampleWithNull() {
        int initialSize = service.getAllSamples().size();
        
        service.updateSample(null);
        
        List<Sample> samples = service.getAllSamples();
        assertEquals(initialSize, samples.size());
    }
    
    @Test
    void testUpdateSampleWithNullId() {
        Sample sample = new Sample("Test", LocalDate.now(), "Test");
        sample.setId(null);
        int initialSize = service.getAllSamples().size();
        
        service.updateSample(sample);
        
        List<Sample> samples = service.getAllSamples();
        assertEquals(initialSize, samples.size());
    }
    
    @Test
    void testUpdateNonExistentSample() {
        Sample nonExistent = new Sample("Non Existent", LocalDate.now(), "Test");
        nonExistent.setId("non-existent-id");
        int initialSize = service.getAllSamples().size();
        
        service.updateSample(nonExistent);
        
        List<Sample> samples = service.getAllSamples();
        assertEquals(initialSize, samples.size());
    }
    
    @Test
    void testDeleteSample() {
        List<Sample> samples = service.getAllSamples();
        Sample sampleToDelete = samples.get(0);
        String idToDelete = sampleToDelete.getId();
        int initialSize = samples.size();
        
        service.deleteSample(idToDelete);
        
        List<Sample> afterDelete = service.getAllSamples();
        assertEquals(initialSize - 1, afterDelete.size());
        assertFalse(service.getSampleById(idToDelete).isPresent());
    }
    
    @Test
    void testDeleteSampleWithNullId() {
        int initialSize = service.getAllSamples().size();
        
        service.deleteSample(null);
        
        List<Sample> samples = service.getAllSamples();
        assertEquals(initialSize, samples.size());
    }
    
    @Test
    void testDeleteNonExistentSample() {
        int initialSize = service.getAllSamples().size();
        
        service.deleteSample("non-existent-id");
        
        List<Sample> samples = service.getAllSamples();
        assertEquals(initialSize, samples.size());
    }
    
    @Test
    void testGetSampleById() {
        List<Sample> samples = service.getAllSamples();
        Sample expected = samples.get(0);
        
        Optional<Sample> result = service.getSampleById(expected.getId());
        
        assertTrue(result.isPresent());
        assertEquals(expected.getId(), result.get().getId());
        assertEquals(expected.getName(), result.get().getName());
    }
    
    @Test
    void testGetSampleByIdNotFound() {
        Optional<Sample> result = service.getSampleById("non-existent-id");
        
        assertFalse(result.isPresent());
    }
    
    @Test
    void testGetSampleByIdWithNull() {
        Optional<Sample> result = service.getSampleById(null);
        
        assertFalse(result.isPresent());
    }
    
    @Test
    void testMultipleOperations() {
        // Add
        Sample newSample = new Sample("Multi Test", LocalDate.now(), "Test");
        service.addSample(newSample);
        String id = newSample.getId();
        
        // Verify add
        assertTrue(service.getSampleById(id).isPresent());
        
        // Update
        newSample.setName("Updated Multi Test");
        service.updateSample(newSample);
        
        // Verify update
        Optional<Sample> updated = service.getSampleById(id);
        assertTrue(updated.isPresent());
        assertEquals("Updated Multi Test", updated.get().getName());
        
        // Delete
        service.deleteSample(id);
        
        // Verify delete
        assertFalse(service.getSampleById(id).isPresent());
    }
}

