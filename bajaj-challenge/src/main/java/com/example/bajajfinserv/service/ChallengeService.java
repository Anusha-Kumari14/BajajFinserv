package com.example.bajajfinserv.service;

import com.example.bajajfinserv.dto.SolutionRequest;
import com.example.bajajfinserv.dto.WebhookRequest;
import com.example.bajajfinserv.dto.WebhookResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ChallengeService implements CommandLineRunner {

    // Injecting values from application.properties
    @Value("${user.name}")
    private String name;
    @Value("${user.regNo}")
    private String regNo;
    @Value("${user.email}")
    private String email;

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public void run(String... args) throws Exception {
        System.out.println("🚀 Starting the Bajaj Finserv Health Challenge...");

        // Step 1 & 2: Generate webhook and get response
        WebhookResponse webhookResponse = generateWebhook();
        if (webhookResponse == null || webhookResponse.getWebhookURL() == null) {
            System.err.println("❌ Failed to generate webhook. Aborting.");
            return;
        }

        System.out.println("✅ Webhook generated successfully!");
        System.out.println("   - URL: " + webhookResponse.getWebhookURL());

        // Step 3: Determine and solve the SQL problem
        String finalQuery = solveSqlProblem();
        System.out.println("📝 Final SQL Query prepared: " + finalQuery);

        // Step 4: Submit the solution
        submitSolution(webhookResponse.getWebhookURL(), webhookResponse.getAccessToken(), finalQuery);
    }

    private WebhookResponse generateWebhook() {
        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
        WebhookRequest requestBody = new WebhookRequest(name, regNo, email);

        System.out.println(" Pinging to generate webhook...");
        try {
            ResponseEntity<WebhookResponse> response = restTemplate.postForEntity(url, requestBody, WebhookResponse.class);
            return response.getBody();
        } catch (Exception e) {
            System.err.println("Error during webhook generation. See details below:");
	    e.printStackTrace(); // This will print the full error
            return null;
        }
    }

    private String solveSqlProblem() {
        // Extract the last two digits from the registration number
        int lastTwoDigits = Integer.parseInt(regNo.substring(regNo.length() - 2));

        if (lastTwoDigits % 2 != 0) {
            // Logic for ODD registration numbers (Question 1)
            System.out.println("RegNo ends in " + lastTwoDigits + " (Odd). Using Query 1.");
            return "SELECT * FROM table_for_odd_question;";
        } else { // NOTE: The extra '}' was removed from before this 'else'
            // Logic for EVEN registration numbers (Question 2)
            System.out.println("RegNo ends in " + lastTwoDigits + " (Even). Using Query 2.");
            // This query calculates the number of younger employees in the same department
            // and orders the result by employee ID in descending order.
            return "SELECT e1.EMP_ID, e1.FIRST_NAME, e1.\"LAST NAME\", d.DEPARTMENT_NAME, (SELECT COUNT(*) FROM EMPLOYEE e2 WHERE e2.DEPARTMENT = e1.DEPARTMENT AND e2.DOB > e1.DOB) AS YOUNGER_EMPLOYEES_COUNT FROM EMPLOYEE e1 JOIN DEPARTMENT d ON e1.DEPARTMENT = d.DEPARTMENT_ID ORDER BY e1.EMP_ID DESC;";
        }
    }

    private void submitSolution(String webhookUrl, String accessToken, String finalQuery) {
        System.out.println(" Submitting final solution...");
        
        String submissionUrl = webhookUrl;

        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", accessToken);

        SolutionRequest requestBody = new SolutionRequest(finalQuery);
        HttpEntity<SolutionRequest> requestEntity = new HttpEntity<>(requestBody, headers);

        try {
            ResponseEntity<String> response = restTemplate.postForEntity(submissionUrl, requestEntity, String.class);
            System.out.println("✅ Solution submitted successfully!");
            System.out.println("   - Status: " + response.getStatusCode());
            System.out.println("   - Response: " + response.getBody());
        } catch (Exception e) {
            System.err.println("❌ Error during solution submission: " + e.getMessage());
        }
    }
}