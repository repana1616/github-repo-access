package com.github.report.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.report.client.GithubApiClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AccessReportService {

    private final GithubService githubService;
    private final GithubApiClient client;

    @Value("${github.org}")
    private String org;

    public AccessReportService(GithubService githubService, GithubApiClient client) {
        this.githubService = githubService;
        this.client = client;
    }

    public Map<String, List<String>> generateReport() throws Exception {

        List<String> repos = githubService.getRepositories();

        Map<String, List<String>> userRepoMap = new HashMap<>();

        ObjectMapper mapper = new ObjectMapper();

        for (String repo : repos) {

            String url = "https://api.github.com/repos/" + org + "/" + repo + "/collaborators";

            String response = client.get(url).getBody();

            JsonNode nodes = mapper.readTree(response);

            for (JsonNode user : nodes) {

                String login = user.get("login").asText();

                userRepoMap
                        .computeIfAbsent(login, k -> new ArrayList<>())
                        .add(repo);
            }
        }

        return userRepoMap;
    }
}