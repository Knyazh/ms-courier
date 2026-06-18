package com.example.mscourier.exception.courierexceptions;

public class CourierNotFoundException extends RuntimeException {

    public CourierNotFoundException() {super("Courier not found");}
}
