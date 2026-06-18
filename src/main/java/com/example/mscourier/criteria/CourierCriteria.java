package com.example.mscourier.criteria;

import com.example.mscourier.enums.CourierStatus;
import lombok.Data;
import lombok.Getter;

@Getter
@Data
public class CourierCriteria {
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private CourierStatus status;

}
