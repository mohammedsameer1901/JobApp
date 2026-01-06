package com.Sameer.JobApp.service;

import com.Sameer.JobApp.model.JobPost;
import com.Sameer.JobApp.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class jobService {
    @Autowired
    private JobRepo repo;
    public void addjob(JobPost jobPost){
       repo.addjob(jobPost);
    }
    public List<JobPost> getAllJobs(){
        return repo.getAllJobs();
    }
}
