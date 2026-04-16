package com.Ss8.Ex1.dto;

import jakarta.validation.constraints.NotBlank;

public class AddressDto {

    @NotBlank(message = "Tên người nhận không được để trống hoặc chỉ chứa khoảng trắng")
    private String receiverName;

    @NotBlank(message = "Địa chỉ không được để trống hoặc chỉ chứa khoảng trắng")
    private String detailedAddress;
}