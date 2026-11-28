package com.example.analyseservice.adapter.out.fake;

import com.example.analyseservice.application.port.out.VerkaufsDatenPort;
import com.example.analyseservice.domain.model.VerkaufsEreignis;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class FakeVerkaufsAdapter implements VerkaufsDatenPort { // <-- implements!

    @Override
    public List<VerkaufsEreignis> holeAlleVerkaeufe() {
        return List.of(
                new VerkaufsEreignis(1L, "Testprodukt A", 5, 10.0),
                new VerkaufsEreignis(2L, "Testprodukt B", 3, 20.0),
                new VerkaufsEreignis(1L, "Testprodukt A", 2, 10.0)
        );
    }
}