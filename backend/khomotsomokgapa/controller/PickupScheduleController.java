package com.enviro.assessment.inter001.khomotsomokgapa.controller;

import com.enviro.assessment.inter001.khomotsomokgapa.model.PickupSchedule;
import com.enviro.assessment.inter001.khomotsomokgapa.service.PickupScheduleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pickups")
@CrossOrigin
public class PickupScheduleController {

    private final PickupScheduleService scheduleService;

    public PickupScheduleController(PickupScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @GetMapping
    public List<PickupSchedule> getAllSchedules() {
        return scheduleService.getAllSchedules();
    }

    @PostMapping
    public PickupSchedule addSchedule(@RequestBody PickupSchedule schedule) {
        return scheduleService.saveSchedule(schedule);
    }
}
