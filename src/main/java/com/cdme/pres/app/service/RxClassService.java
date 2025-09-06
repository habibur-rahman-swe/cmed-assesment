package com.cdme.pres.app.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.cdme.pres.app.model.RxClassResponse;

@Service
public class RxClassService {

    private final RestTemplate restTemplate = new RestTemplate();

    public RxClassResponse getRxClasses() {
        String url = "https://rxnav.nlm.nih.gov/REST/rxclass/allClasses.json?classTypes=TC+SCHEDULE";
        return restTemplate.getForObject(url, RxClassResponse.class);
    }
}