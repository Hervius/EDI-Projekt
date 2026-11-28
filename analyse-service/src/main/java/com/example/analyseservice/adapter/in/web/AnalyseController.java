package com.example.analyseservice.adapter.in.web;

import ch.qos.logback.core.model.Model;
import com.example.analyseservice.application.service.AnalyseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/analyse")
public class AnalyseController {

    private final AnalyseService analyseService;

    public AnalyseController(AnalyseService analyseService) {
        this.analyseService = analyseService;
    }

    @GetMapping("/umsatz")
    public Map<String, Double> getGesamtUmsatz() {
        double umsatz = analyseService.berechneGesamtUmsatz();
        return Map.of("gesamtUmsatz", umsatz);
    }
}
