package com.enviro.assessment.inter001.khomotsomokgapa.controller;

import com.enviro.assessment.inter001.khomotsomokgapa.model.RecyclingBin;
import com.enviro.assessment.inter001.khomotsomokgapa.service.RecyclingBinService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bins")
@CrossOrigin
public class RecyclingBinController {

    private final RecyclingBinService binService;

    public RecyclingBinController(RecyclingBinService binService) {
        this.binService = binService;
    }

    @GetMapping
    public List<RecyclingBin> getAllBins() {
        return binService.getAllBins();
    }

    @PostMapping
    public RecyclingBin addBin(@RequestBody RecyclingBin bin) {
        return binService.saveBin(bin);
    }
}
