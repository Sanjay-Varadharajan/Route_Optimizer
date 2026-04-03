package com.ambulance.route_optimizer.service;

import com.ambulance.route_optimizer.dto.Route;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class RealRouteService {

    private final RestTemplate restTemplate;
    private static final String API_KEY = "eyJvcmciOiI1YjNjZTM1OTc4NTExMTAwMDFjZjYyNDgiLCJpZCI6IjcxMWRiYTQ3YjI5ODQ5YWZhZTllOTQ3ZGU5MzkxMDk0IiwiaCI6Im11cm11cjY0In0=";

    public RealRouteService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Route getRoute(double startLat, double startLon, double endLat, double endLon) throws Exception {

        String url = "https://api.openrouteservice.org/v2/directions/driving-car";
        String requestBody = """
        {
          "coordinates": [
            [%f, %f],
            [%f, %f]
          ]
        }
        """.formatted(startLon, startLat, endLon, endLat);

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "eyJvcmciOiI1YjNjZTM1OTc4NTExMTAwMDFjZjYyNDgiLCJpZCI6IjcxMWRiYTQ3YjI5ODQ5YWZhZTllOTQ3ZGU5MzkxMDk0IiwiaCI6Im11cm11cjY0In0=");
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, entity, String.class);

        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.getBody());

        double distanceKm = root.path("routes").get(0).path("summary").path("distance").asDouble() / 1000;
        double etaMin = root.path("routes").get(0).path("summary").path("duration").asDouble() / 60;

        Route route = new Route();
        route.setRouteName("Best Route");
        route.setDistance(distanceKm);
        route.setEta(etaMin);
        route.setCongestionLevel(1); // placeholder
        route.setScore(100 - etaMin); // simple scoring logic

        return route;
    }
}