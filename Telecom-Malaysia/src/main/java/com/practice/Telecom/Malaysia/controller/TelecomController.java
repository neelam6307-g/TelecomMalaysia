package com.practice.Telecom.Malaysia.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.practice.Telecom.Malaysia.dto.TelecomRequest;
import com.practice.Telecom.Malaysia.entity.TelecomEntity;
import com.practice.Telecom.Malaysia.service.TelecomService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/telecom")
public class TelecomController {

    private final TelecomService telecomService;

    public TelecomController(TelecomService telecomService) {
        this.telecomService = telecomService;
    }

    @PostMapping("/save")
    public ResponseEntity<String> saveTelecomDetails(@RequestBody @Valid TelecomEntity request) throws JsonProcessingException {
       // telecomService.saveTelecomDetails(request);

       // ObjectMapper mapper = new ObjectMapper();
        //Object jsonObject = mapper.readValue(request, Object.class);
       // String prettyJson = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(request);
        // System.out.println("getting data" +  request.getSiteId());
        //request.getSiteId();
        if (request != null){
           telecomService.saveTelecomDetails(request);
        }

       // System.out.println("getting data" + request.toString());
        return ResponseEntity.ok("Telecom details saved successfully!");

    }
}
