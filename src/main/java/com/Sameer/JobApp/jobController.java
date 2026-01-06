package com.Sameer.JobApp;

import com.Sameer.JobApp.model.JobPost;
import com.Sameer.JobApp.service.jobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class jobController {
    @Autowired
    private jobService jobService;
    @GetMapping({"/","home"})
    public String home(){
        return "home";
    }
    @GetMapping ("addjob")
    public String addjob(){
        return "addjob";
    }
    @PostMapping("handleForm")
    public String handleform(JobPost jobPost){
        jobService.addjob(jobPost);
        return "success";
    }
    @GetMapping("viewalljobs")
    public String viewalljobs(Model m){
        List<JobPost> jobs=jobService.getAllJobs();
        m.addAttribute("jobPosts",jobs);
        return "viewalljobs";
    }
}
