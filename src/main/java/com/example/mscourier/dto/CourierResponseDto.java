package com.example.mscourier.dto;


import com.example.mscourier.enums.CourierStatus;
import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourierResponseDto {
    private Long id;

    private String firstName;

    private String lastName;

    private String phoneNumber;

    private CourierStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
