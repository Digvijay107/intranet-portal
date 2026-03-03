package com.company.intranet.modules.holiday.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HolidayResponse {

    private UUID id;
    private String name;
    private LocalDate holidayDate;
    private String country;
    private String developmentCenter;
}
