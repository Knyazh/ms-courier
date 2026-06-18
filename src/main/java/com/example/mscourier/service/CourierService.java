package com.example.mscourier.service;

import com.example.mscourier.criteria.CourierCriteria;
import com.example.mscourier.criteria.PageCriteria;
import com.example.mscourier.dao.entity.CourierEntity;
import com.example.mscourier.dao.repository.CourierRepository;
import com.example.mscourier.dto.CourierRequestDto;
import com.example.mscourier.dto.CourierResponseDto;
import com.example.mscourier.enums.CourierStatus;
import com.example.mscourier.exception.courierexceptions.CourierNotFoundException;
import com.example.mscourier.mapper.CourierMapper;
import com.example.mscourier.specification.CourierSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourierService {

    private final CourierRepository courierRepository;
    private final CourierMapper courierMapper;

    public Page<CourierResponseDto> getCouriers(CourierCriteria criteria,
                                                PageCriteria pageCriteria) {

        var pageable = PageRequest.of(
                pageCriteria.getPageNumber(),
                pageCriteria.getCount()
        );

        return courierRepository
                .findAll(CourierSpecification.filterBy(criteria), pageable)
                .map(courierMapper::toDto);
    }

    public CourierResponseDto getCourierById(Long id) {
        return courierMapper.toDto(fetchCourierById(id));
    }

    public List<CourierResponseDto> findAvailableCouriers() {

        return courierRepository.findAllByStatus(CourierStatus.FREE)
                .stream()
                .map(courierMapper::toDto)
                .toList();
    }

    public CourierResponseDto assignAvailableCourier() {

        CourierEntity courier = courierRepository
                .findFirstByStatus(CourierStatus.FREE)
                .orElseThrow(CourierNotFoundException::new);

        courier.setStatus(CourierStatus.BUSY);
        courier.setUpdatedAt(LocalDateTime.now());

        courierRepository.save(courier);

        return courierMapper.toDto(courier);
    }

    public CourierResponseDto createCourier(CourierRequestDto request) {

        CourierEntity courier = courierMapper.toEntity(request);

        courier.setStatus(CourierStatus.FREE);
        courier.setCreatedAt(LocalDateTime.now());
        courier.setUpdatedAt(LocalDateTime.now());

        courierRepository.save(courier);

        return courierMapper.toDto(courier);
    }

    public void markCourierBusy(Long courierId) {

        CourierEntity courier = fetchCourierById(courierId);

        courier.setStatus(CourierStatus.BUSY);
        courier.setUpdatedAt(LocalDateTime.now());

        courierRepository.save(courier);
    }

    public void markCourierFree(Long courierId) {

        CourierEntity courier = fetchCourierById(courierId);

        courier.setStatus(CourierStatus.FREE);
        courier.setUpdatedAt(LocalDateTime.now());

        courierRepository.save(courier);
    }

    private CourierEntity fetchCourierById(Long courierId) {

        return courierRepository.findById(courierId)
                .orElseThrow(CourierNotFoundException::new);
    }
}