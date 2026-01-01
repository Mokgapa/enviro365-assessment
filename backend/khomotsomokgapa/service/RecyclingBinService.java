package com.enviro.assessment.inter001.khomotsomokgapa.service;

import com.enviro.assessment.inter001.khomotsomokgapa.model.RecyclingBin;
import com.enviro.assessment.inter001.khomotsomokgapa.repository.RecyclingBinRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecyclingBinService {

    private final RecyclingBinRepository recyclingBinRepository;

    public RecyclingBinService(RecyclingBinRepository recyclingBinRepository) {
        this.recyclingBinRepository = recyclingBinRepository;
    }

    public List<RecyclingBin> getAllBins() {
        return recyclingBinRepository.findAll();
    }

    public RecyclingBin saveBin(RecyclingBin bin) {
        return recyclingBinRepository.save(bin);
    }
}
