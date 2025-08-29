package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import java.util.*;

@SpringBootApplication
public class QualifierAppApplication implements CommandLineRunner {

    // Inject RestTemplate for HTTP requests
    @Autowired
    private RestTemplate restTemplate;

    public static void main(String[] args) {
        SpringApplication.run(QualifierAppApplication.class, args);
    }

    // Step 1: Provide RestTemplate bean for dependency
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    // Step 2: Place ALL your startup logic here (runs automatically)
    @Override
    public void run(String... args) throws Exception {
        // === Prepare your personal details ===
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "PRACHI JANAKKUMAR KAPOPARA"); // change name if required
        requestBody.put("regNo", "22BCT0258"); // your actual regNo
        requestBody.put("email", "prachikapopara2004@gmail.com"); // your actual email

        // === Prepare headers ===
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // === Make POST request to get webhook and accessToken ===
        String setupUrl = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
        HttpEntity<Map<String, String>> entity = new HttpEntity<>(requestBody, headers);
        ResponseEntity<Map> response = restTemplate.postForEntity(setupUrl, entity, Map.class);

        // === Display info to help debug ===
        System.out.println("Response from webhook generation:");
        System.out.println(response.getBody());

        // === Extract webhookUrl and accessToken from response ===
        String webhookUrl = "";
        String accessToken = "";
        if (response.getBody() != null) {
            // Make sure response maps match your actual response structure
            webhookUrl = response.getBody().get("webhook").toString();
            accessToken = response.getBody().get("accessToken").toString();
        }

        // === Write your SQL solution for the assigned question ===
        // You should solve the SQL using the content sent to your regNo's corresponding Google Drive link.
        String finalQuery = "SELECT ..."; // Replace with your actual SQL answer string

        // === Prepare submission body and authorization headers ===
        Map<String, String> solutionBody = new HashMap<>();
        solutionBody.put("finalQuery", finalQuery);

        HttpHeaders solutionHeaders = new HttpHeaders();
        solutionHeaders.setContentType(MediaType.APPLICATION_JSON);
        solutionHeaders.setBearerAuth(accessToken); // Sets JWT as Bearer

        HttpEntity<Map<String, String>> solutionEntity = new HttpEntity<>(solutionBody, solutionHeaders);

        // === Send your SQL answer to the webhook endpoint ===
        ResponseEntity<String> webhookResponse = restTemplate.postForEntity(webhookUrl, solutionEntity, String.class);

        System.out.println("Response after submitting SQL:");
        System.out.println(webhookResponse.getBody());
    }
}
