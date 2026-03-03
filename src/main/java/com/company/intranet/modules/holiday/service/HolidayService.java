package com.company.intranet.modules.holiday.service;

import com.company.intranet.modules.holiday.dto.HolidayRequest;
import com.company.intranet.modules.holiday.dto.HolidayResponse;
import com.company.intranet.modules.holiday.entity.Holiday;
import com.company.intranet.modules.holiday.repository.HolidayRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class HolidayService {

    private final HolidayRepository holidayRepository;

    public HolidayService(HolidayRepository holidayRepository) {
        this.holidayRepository = holidayRepository;
    }

    public HolidayResponse create(HolidayRequest request) {

        Holiday holiday = new Holiday();
        holiday.setName(request.getName());
        holiday.setHolidayDate(request.getHolidayDate());
        holiday.setCountry(request.getCountry());
        holiday.setDevelopmentCenter(request.getDevelopmentCenter());

        Holiday saved = holidayRepository.save(holiday);
        return mapToResponse(saved);
    }

    public List<HolidayResponse> getAll() {
        return holidayRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private HolidayResponse mapToResponse(Holiday holiday) {
        HolidayResponse response = new HolidayResponse();
        response.setId(holiday.getId());
        response.setName(holiday.getName());
        response.setHolidayDate(holiday.getHolidayDate());
        response.setCountry(holiday.getCountry());
        response.setDevelopmentCenter(holiday.getDevelopmentCenter());
        return response;
    }
}
