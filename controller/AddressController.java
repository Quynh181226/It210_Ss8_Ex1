package com.Ss8.Ex1.controller;

import com.Ss8.Ex1.dto.AddressDto;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/address")
public class AddressController {

    @PostMapping("/update")

    public ResponseEntity<String> updateAddress(@Valid @RequestBody AddressDto addressDto) {

        return ResponseEntity.ok("Cập nhật địa chỉ thành công !!");
    }
}