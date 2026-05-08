package com.ponraj.lazy_notes.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TokenService {
    @Value("${azure.speech.key}")
    private String key;

    @Value("${azure.speech.region}")
    private String region;

    public ResponseEntity<String> getToken() {
        String url = "https://" + region + ".api.cognitive.microsoft.com/sts/v1.0/issueToken";

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.set("Ocp-Apim-Subscription-Key", key);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<String> response =
                restTemplate.exchange(url, HttpMethod.POST, entity, String.class);

        return ResponseEntity.ok(response.getBody());
    }
}
