package com.github.report.Controller;

import com.github.report.service.AccessReportService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class AccessReportController {

    private final AccessReportService service;

    public AccessReportController(AccessReportService service) {
        this.service = service;
    }

    @GetMapping("/api/github/access-report")
    public Map<String, List<String>> getAccessReport() throws Exception {

        return service.generateReport();
    }
}