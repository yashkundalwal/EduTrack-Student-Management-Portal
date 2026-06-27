package com.marvellous.MarvellousPortal.service;

import com.marvellous.MarvellousPortal.Entity.BatchEntry;
import com.marvellous.MarvellousPortal.Repository.BatchEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Component
public class BatchEntryService
{
    @Autowired
    private BatchEntryRepository batchEntryRepository;

    // C : Create
    // POST
    public List<BatchEntry> saveEntries(List<BatchEntry> batchEntry)
    {
        return (batchEntryRepository.saveAll(batchEntry));
    }

    // R : Read
    // GET
    public List<BatchEntry> getAll()
    {
        return batchEntryRepository.findAll();
    }

    // R : Read
    // GET
    public Optional<BatchEntry> findById(String id)
    {
        return batchEntryRepository.findById(id);
    }

    // D : Delete
    // DELETE
    public void deleteById(String id)
    {
        batchEntryRepository.deleteById(id);
    }
}
