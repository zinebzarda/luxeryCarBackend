package com.rideLuxury.luxuryCars.form;


import org.springframework.stereotype.Component;

@Component
public class FormMapper {

    public Form toEntity(FormDTO dto) {
        Form form = new Form();
        form.setId(dto.getId());
        form.setCarModel(dto.getCarModel());
        form.setCarColor(dto.getCarColor());
        form.setStartDate(dto.getStartDate());
        form.setEndDate(dto.getEndDate());
        form.setMessage(dto.getMessage());
        form.setName(dto.getName());
        form.setCountry(dto.getCountry());
        form.setPhone(dto.getPhone());
        form.setEmail(dto.getEmail());
        form.setAcceptedDataProtection(dto.isAcceptedDataProtection());
        form.setJoinCommunity(dto.isJoinCommunity());
        return form;
    }

    public FormDTO toDto(Form form) {
        FormDTO dto = new FormDTO();
        dto.setId(form.getId());
        dto.setCarModel(form.getCarModel());
        dto.setCarColor(form.getCarColor());
        dto.setStartDate(form.getStartDate());
        dto.setEndDate(form.getEndDate());
        dto.setMessage(form.getMessage());
        dto.setName(form.getName());
        dto.setCountry(form.getCountry());
        dto.setPhone(form.getPhone());
        dto.setEmail(form.getEmail());
        dto.setAcceptedDataProtection(form.isAcceptedDataProtection());
        dto.setJoinCommunity(form.isJoinCommunity());
        return dto;
    }
}
