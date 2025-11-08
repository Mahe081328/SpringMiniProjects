package com.example.project1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.project1.model.ReviewData;
import com.example.project1.repo.ReviewRepo;
import java.util.*;

@Service
public class ReviewService {
    
    @Autowired
    private ReviewRepo rr;

    public List<ReviewData> getRev(){
        return rr.findAll();    
    }
    public ReviewData save(ReviewData rd){
        if (rd.getClientId() == null || rd.getClientId().isEmpty()) {
        Optional<ReviewData> lastClient = rr.findTopByOrderByClientIdDesc();
        String newClientId;

        if (lastClient.isPresent()) {
            String lastId = lastClient.get().getClientId(); 
            int num = Integer.parseInt(lastId.substring(1)); 
            newClientId = String.format("C%03d", num + 1);  
        } else {
            newClientId = "C001"; 
        }

        rd.setClientId(newClientId);
    }
        return rr.save(rd);
    }
}
