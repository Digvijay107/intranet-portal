package com.company.intranet.modules.holiday.repository;

import com.company.intranet.modules.holiday.entity.Holiday;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface HolidayRepository extends JpaRepository<Holiday, UUID> {
}
