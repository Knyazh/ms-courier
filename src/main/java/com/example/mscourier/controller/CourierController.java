package com.example.mscourier.controller;

import com.example.mscourier.criteria.CourierCriteria;
import com.example.mscourier.criteria.PageCriteria;
import com.example.mscourier.dto.CourierRequestDto;
import com.example.mscourier.dto.CourierResponseDto;
import com.example.mscourier.service.CourierService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequiredArgsConstructor
@RequestMapping("/couriers")
public class CourierController {

    private final CourierService courierService;

    @GetMapping
    public Page<CourierResponseDto> getCouriers(PageCriteria pageCriteria,
                                                CourierCriteria courierCriteria) {

        return courierService.getCouriers(
                courierCriteria,
                pageCriteria
        );
    }

    @GetMapping("/{id}")
    public CourierResponseDto getCourierById(@PathVariable Long id) {
        return courierService.getCourierById(id);
    }

    @PostMapping("/assign-available")
    public CourierResponseDto assignAvailableCourier() {
        return courierService.assignAvailableCourier();
    }

    @GetMapping("/available-couriers")
    public List<CourierResponseDto> getAvailableCouriers() {
        return courierService.findAvailableCouriers();
    }

    @PostMapping
    @ResponseStatus(CREATED)
    public CourierResponseDto createCourier(
            @Valid @RequestBody CourierRequestDto request) {

        return courierService.createCourier(request);
    }
}