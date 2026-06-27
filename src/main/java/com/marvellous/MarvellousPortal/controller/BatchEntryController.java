package com.marvellous.MarvellousPortal.controller;

import com.marvellous.MarvellousPortal.Entity.BatchEntry;
import com.marvellous.MarvellousPortal.service.BatchEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("batches")
public class
BatchEntryController
{
    @Autowired
    private BatchEntryService batchEntryService;

    @GetMapping
    public ResponseEntity<?> getAll()
    {
        List <BatchEntry> alldata = batchEntryService.getAll();

        if(alldata != null && !alldata.isEmpty())
        {
            return new ResponseEntity<>(alldata,HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<List<BatchEntry>> createEntries(@RequestBody List<BatchEntry> myentry)
    {
        try
        {
            List<BatchEntry> savedentries = batchEntryService.saveEntries( myentry);
            return  new ResponseEntity<>(savedentries, HttpStatus.CREATED);
        }
        catch (Exception e)
        {
            return  new ResponseEntity<List<BatchEntry>>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/id/{myid}")
    public ResponseEntity<BatchEntry> getBatchEntryById(@PathVariable String myid)
    {
        //return  batchEntryService.findById(myid).orElse(null);
        Optional<BatchEntry> batchEntry = batchEntryService.findById(myid);
        if(batchEntry.isPresent())
        {
            return  new ResponseEntity<BatchEntry>(batchEntry.get(), HttpStatus.OK);
        }
        else
        {
            return  new ResponseEntity<BatchEntry>(HttpStatus.NOT_FOUND);
        }

    }

    @DeleteMapping("/id/{myid}")
    public ResponseEntity<?> deleteEntryById(@PathVariable String myid)
    {
        batchEntryService.deleteById(myid);
        return  new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/id/{myid}")
    public ResponseEntity<?> updateEntryById(@PathVariable String myid, @RequestBody BatchEntry myentry)
    {
        BatchEntry old = batchEntryService.findById(myid).orElse(null);
        if(old != null)
        {
            old.setName(myentry.getName());
            old.setFees(myentry.getFees());
            batchEntryService.saveEntries((List<BatchEntry>) old);
            return new ResponseEntity<>(old,HttpStatus.OK);
        }
        else
        {
            return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
