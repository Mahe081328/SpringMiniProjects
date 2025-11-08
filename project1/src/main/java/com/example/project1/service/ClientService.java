package com.example.project1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.project1.repo.ClientRepo;
import java.util.*;
import com.example.project1.model.ClientData;


@Service
public class ClientService {
    
    @Autowired
    private ClientRepo cr;

    public List<ClientData> getall(){
        return cr.findAll();
    }

    public ClientData save(ClientData cd){
    if (cd.getClientId() == null || cd.getClientId().isEmpty()) {
        Optional<ClientData> lastClient = cr.findTopByOrderByClientIdDesc();
        String newClientId;

        if (lastClient.isPresent()) {
            String lastId = lastClient.get().getClientId(); 
            int num = Integer.parseInt(lastId.substring(1)); 
            newClientId = String.format("C%03d", num + 1);  
        } else {
            newClientId = "C001"; 
        }

        cd.setClientId(newClientId);
    }

    return cr.save(cd);
}

}
