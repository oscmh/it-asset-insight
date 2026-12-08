package com.example.assetinsight.assistant;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import java.time.Duration;
import java.util.Map;

@Component
public class HttpCopilotStudioClient implements CopilotStudioClient {
    private final RestClient restClient;
    private final String endpoint;
    private final String bearerToken;
    public HttpCopilotStudioClient(RestClient.Builder builder,
            @Value("${copilot.studio.endpoint:}") String endpoint,
            @Value("${copilot.studio.bearer-token:}") String bearerToken) {
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(Duration.ofSeconds(3));
        requestFactory.setReadTimeout(Duration.ofSeconds(15));
        this.restClient = builder.requestFactory(requestFactory).build();
        this.endpoint = endpoint; this.bearerToken = bearerToken;
    }
    @Override public boolean isConfigured() { return endpoint != null && !endpoint.isBlank(); }
    @Override public String ask(String question, String assetContext) {
        if (!isConfigured()) throw new CopilotNotConfiguredException();
        try {
            var request = restClient.post().uri(endpoint).contentType(MediaType.APPLICATION_JSON);
            if (bearerToken != null && !bearerToken.isBlank())
                request.header(HttpHeaders.AUTHORIZATION, "Bearer " + bearerToken);
            CopilotResponse result = request.body(Map.of("question", question, "assetContext", assetContext))
                    .retrieve().body(CopilotResponse.class);
            if (result == null || result.answer() == null || result.answer().isBlank())
                throw new CopilotUnavailableException("Copilot Studio returned an empty answer");
            return result.answer();
        } catch (RestClientException ex) {
            throw new CopilotUnavailableException("Copilot Studio could not be reached");
        }
    }
    private record CopilotResponse(String answer) {}
}
