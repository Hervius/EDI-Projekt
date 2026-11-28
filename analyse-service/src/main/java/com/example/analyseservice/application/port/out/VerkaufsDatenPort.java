package com.example.analyseservice.application.port.out;

import com.example.analyseservice.domain.model.VerkaufsEreignis;
import java.util.List;

// WICHTIG: interface statt class!
public interface VerkaufsDatenPort {
    List<VerkaufsEreignis> holeAlleVerkaeufe();
}