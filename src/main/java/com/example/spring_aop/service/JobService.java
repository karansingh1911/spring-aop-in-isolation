package com.example.spring_aop.service;

import com.example.spring_aop.model.Job;
import com.example.spring_aop.repository.JobRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepository repo;

    @Cacheable(value="jobs",unless = "#result == null")
    public List<Job> getJobs(){
        return repo.findAll();
    }

    @Cacheable(value="jobs", key= "#jobId",unless = "#result == null")
    public Job getJob(int jobId) {
        return repo.findById(jobId).orElseThrow(()-> new EntityNotFoundException("The Job with this ID isn't found"));
    }

    @Transactional
    @CachePut(value = "job", key = "#jobId")
    @CacheEvict(allEntries=true)
    public void updateJob(int jobId,Job job) {
        repo.findById(jobId).orElseThrow(()-> new EntityNotFoundException("Job to be updated not found"));
        job.setJobId(jobId);
        repo.save(job);

    }
    @Transactional
    @CacheEvict(allEntries=true)
    public void deleteJob(int jobId) {
        repo.deleteById(jobId);
    }
    @Transactional
    @CacheEvict(value = "jobs", allEntries = true)
    public void createJob(Job job) {
        repo.save(job);
        }
}
