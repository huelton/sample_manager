package com.sample.rcp.service;

import com.sample.rcp.model.Sample;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

/**
 * Manages persistence and operations on sample records.
 * Maintains data in memory during application execution.
 */
public class SampleService {
    private static SampleService singleton;
    private final List<Sample> dataStore;
    
    private SampleService() {
        dataStore = new ArrayList<>();
        initializeDefaultData();
    }
    
    private void initializeDefaultData() {
        LocalDate today = LocalDate.now();
        dataStore.add(new Sample("Sample A", today.minusDays(5), "Initial test record"));
        dataStore.add(new Sample("Sample B", today.minusDays(3), "Second example record"));
        dataStore.add(new Sample("Sample C", today, "Third record"));
    }
    
    public static synchronized SampleService getInstance() {
        if (singleton == null) {
            singleton = new SampleService();
        }
        return singleton;
    }
    
    public List<Sample> getAllSamples() {
        return new ArrayList<>(dataStore);
    }
    
    public void addSample(Sample sample) {
        if (sample == null) {
            return;
        }
        dataStore.add(sample);
    }
    
    public void updateSample(Sample updated) {
        if (updated == null || updated.getId() == null) {
            return;
        }
        
        for (int i = 0; i < dataStore.size(); i++) {
            if (dataStore.get(i).getId().equals(updated.getId())) {
                dataStore.set(i, updated);
                break;
            }
        }
    }
    
    public void deleteSample(String sampleId) {
        if (sampleId == null) {
            return;
        }
        Iterator<Sample> it = dataStore.iterator();
        while (it.hasNext()) {
            if (it.next().getId().equals(sampleId)) {
                it.remove();
                break;
            }
        }
    }
    
    public Optional<Sample> getSampleById(String id) {
        return dataStore.stream()
            .filter(s -> s.getId().equals(id))
            .findFirst();
    }
}

