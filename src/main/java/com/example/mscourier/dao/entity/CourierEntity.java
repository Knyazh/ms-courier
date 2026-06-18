package com.example.mscourier.dao.entity;

import com.example.mscourier.enums.CourierStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "couriers")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourierEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;

    private String lastName;

    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    private CourierStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
