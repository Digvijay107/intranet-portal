package com.company.intranet.modules.holiday.controller;

import com.company.intranet.common.dto.ApiResponse;
import com.company.intranet.modules.holiday.dto.HolidayRequest;
import com.company.intranet.modules.holiday.dto.HolidayResponse;
import com.company.intranet.modules.holiday.service.HolidayService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/holidays")
public class HolidayController {

    private final HolidayService holidayService;

    public HolidayController(HolidayService holidayService) {
        this.holidayService = holidayService;
    }

    @PostMapping("/create")
    public ApiResponse<HolidayResponse> create(@RequestBody HolidayRequest request) {
        return new ApiResponse<>(
                "SUCCESS",
                "Holiday created",
                holidayService.create(request)
        );
    }

    @GetMapping("/list")
    public ApiResponse<List<HolidayResponse>> getAll() {
        return new ApiResponse<>(
                "SUCCESS",
                "Holidays fetched",
                holidayService.getAll()
        );
    }
}
