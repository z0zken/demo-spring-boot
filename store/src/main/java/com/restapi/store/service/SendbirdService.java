package com.restapi.store.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;


@Service
public class SendbirdService {
    @Value("${sendbird.api-token}")
    private String apiToken;

    @Value("${sendbird.app-id}")
    private String appId;

    private final RestTemplate restTemplate = new RestTemplate();

    private HttpHeaders buildHeaders(){
        org.springframework.http.HttpHeaders headers = new HttpHeaders();
        headers.set("Api-Token", apiToken);
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }

    public ResponseEntity<String> getChannelMessages(String channelUrl, int limit, String token) {
        String url = "https://api-" + appId + ".sendbird.com/v3/group_channels/" + channelUrl + "/messages";

        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(url)
                .queryParam("message_ts", System.currentTimeMillis())
                .queryParam("prev_limit", limit)
                .queryParam("next_limit", 0)
                .queryParam("include", true)
                .queryParam("reverse", false);

        if (token != null && !token.isEmpty()) {
            builder.queryParam("message_id", token);
        }

        HttpEntity<String> entity = new HttpEntity<>(buildHeaders());

        return restTemplate.exchange(
                builder.toUriString(),
                HttpMethod.GET,
                entity,
                String.class
        );
    }
}
