package com.enviro.assessment.inter001.khomotsomokgapa.service;

import com.enviro.assessment.inter001.khomotsomokgapa.model.Waste;
import com.enviro.assessment.inter001.khomotsomokgapa.repository.WasteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WasteService {

    private final WasteRepository wasteRepository;

    public WasteService(WasteRepository wasteRepository) {
        this.wasteRepository = wasteRepository;
    }

    public List<Waste> getAllWaste() {
        return wasteRepository.findAll();
    }

    public Waste saveWaste(Waste waste) {
        return wasteRepository.save(waste);
    }
}
