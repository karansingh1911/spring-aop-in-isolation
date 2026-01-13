package com.example.spring_aop.controller;

import com.example.spring_aop.model.Job;
import com.example.spring_aop.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class JobController {

    @Autowired
    private JobService service;

    @GetMapping("/jobs")
    public ResponseEntity<List<Job>> getJobs() {
        return new ResponseEntity<>(service.getJobs(), HttpStatus.OK);

    }
    @GetMapping("/jobs/{jobId}")
    public ResponseEntity<Job> getJob(@PathVariable int jobId){
        return new ResponseEntity<>(service.getJob(jobId),HttpStatus.OK);
    }
    @PutMapping("/jobs/{jobId}")
    public ResponseEntity<Void> updateJob(@PathVariable int jobId, @RequestBody Job job){
        service.updateJob(jobId,job);
        return new ResponseEntity<>(HttpStatus.ACCEPTED)  ;
    }
    @DeleteMapping("/jobs/{jobId}")
    public ResponseEntity<Void> deleteJob(@PathVariable int jobId){
        service.deleteJob(jobId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @PostMapping("/jobs")
    public ResponseEntity<Void> updateJob( @RequestBody Job job){
        service.createJob(job);
        return new ResponseEntity<>(HttpStatus.CREATED)  ;
    }
}
