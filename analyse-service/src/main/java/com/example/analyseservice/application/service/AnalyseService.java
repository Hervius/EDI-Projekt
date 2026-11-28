package com.example.analyseservice.application.service;

import com.example.analyseservice.application.port.out.VerkaufsDatenPort;
import com.example.analyseservice.domain.model.VerkaufsEreignis;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnalyseService {

    private final VerkaufsDatenPort verkaufsDatenPort;

    public AnalyseService(VerkaufsDatenPort verkaufsDatenPort) {
        this.verkaufsDatenPort = verkaufsDatenPort;
    }

    public double berechneGesamtUmsatz() {
        List<VerkaufsEreignis> verkaeufe = verkaufsDatenPort.holeAlleVerkaeufe();
        return verkaeufe.stream()
                .mapToDouble(VerkaufsEreignis::getGesamtUmsatz)
                .sum();
    }
}
