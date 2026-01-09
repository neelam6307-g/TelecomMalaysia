package com.practice.Telecom.Malaysia.service;

import com.practice.Telecom.Malaysia.dto.TelecomRequest;
import com.practice.Telecom.Malaysia.entity.TelecomEntity;
import com.practice.Telecom.Malaysia.repository.TelecomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

@Service
public class TelecomServiceImpl implements TelecomService {

    @Autowired
    private final TelecomRepository repository;
    private final RestTemplate restTemplate;

    public TelecomServiceImpl(TelecomRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    @Override
    @Transactional
    public void saveTelecomDetails(TelecomEntity request) {

        // Map DTO → Entity
        //TelecomEntity entity = new TelecomEntity();
       // entity.setSiteId(request.getSiteId());
        //entity.getBillingAcctNo(request.getBillingAcctNo());

        //TelecomEntity savedEntity = repository.save( entity);
        repository.save(request);

        // Return DB ID
        //return savedEntity.getId();

    }
}
