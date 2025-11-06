package com.rideLuxury.luxuryCars.form;

import lombok.Data;
import java.time.LocalDate;

@Data
public class FormDTO {
    private Long id;
    private String carModel;
    private String carColor;
    private LocalDate startDate;
    private LocalDate endDate;
    private String message;
    private String name;
    private String country;
    private String phone;
    private String email;
    private boolean acceptedDataProtection;
    private boolean joinCommunity;
}