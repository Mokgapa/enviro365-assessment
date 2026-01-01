package com.enviro.assessment.inter001.khomotsomokgapa.service;

import com.enviro.assessment.inter001.khomotsomokgapa.model.PickupSchedule;
import com.enviro.assessment.inter001.khomotsomokgapa.repository.PickupScheduleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PickupScheduleService {

    private final PickupScheduleRepository pickupScheduleRepository;

    public PickupScheduleService(PickupScheduleRepository pickupScheduleRepository) {
        this.pickupScheduleRepository = pickupScheduleRepository;
    }

    public List<PickupSchedule> getAllSchedules() {
        return pickupScheduleRepository.findAll();
    }

    public PickupSchedule saveSchedule(PickupSchedule schedule) {
        return pickupScheduleRepository.save(schedule);
    }
}
