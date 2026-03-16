package com.github.report.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.report.client.GithubApiClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GithubService {

    private final GithubApiClient client;

    @Value("${github.org}")
    private String org;

    public GithubService(GithubApiClient client) {
        this.client = client;
    }

    public List<String> getRepositories() throws Exception {

        String url = "https://api.github.com/orgs/" + org + "/repos";

        String response = client.get(url).getBody();

        ObjectMapper mapper = new ObjectMapper();
        JsonNode nodes = mapper.readTree(response);

        List<String> repos = new ArrayList<>();

        for (JsonNode node : nodes) {
            repos.add(node.get("name").asText());
        }

        return repos;
    }
}