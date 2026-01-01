package com.enviro.assessment.inter001.khomotsomokgapa.controller;

import com.enviro.assessment.inter001.khomotsomokgapa.model.Waste;
import com.enviro.assessment.inter001.khomotsomokgapa.service.WasteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/waste")
@CrossOrigin
public class WasteController {

    private final WasteService wasteService;

    public WasteController(WasteService wasteService) {
        this.wasteService = wasteService;
    }

    @GetMapping
    public List<Waste> getAllWaste() {
        return wasteService.getAllWaste();
    }

    @PostMapping
    public Waste addWaste(@RequestBody Waste waste) {
        return wasteService.saveWaste(waste);
    }
}
