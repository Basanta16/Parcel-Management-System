package com.example.parcelmanagement.controller;


import com.example.parcelmanagement.pojo.CustomerPojo;
import com.example.parcelmanagement.pojo.CustomerResponseProjection;
import com.example.parcelmanagement.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class CustomerController {

       private final CustomerService customerService;


    @PostMapping("/save")
    public ResponseEntity<String> saveCustomer(@RequestBody CustomerPojo customerPojo) {
        Integer serialNumber = customerService.createCustomerDetails(customerPojo);
        return ResponseEntity.status(HttpStatus.CREATED).body(customerPojo.getName()
                + " is assigned to Serial No. "
                + serialNumber
                + " for "
                + customerPojo.getParcelType());
    }

    @GetMapping("/getAllCustomers/{parcelTypeName}")
    public ResponseEntity<List<CustomerResponseProjection>> getAllCustomers(@PathVariable("parcelTypeName") String parcelTypeName) {
        List<CustomerResponseProjection> allCustomerDetails = customerService.getAllCustomerDetailsByParcelType(parcelTypeName);
        return ResponseEntity.status(HttpStatus.OK).body(allCustomerDetails);
    }

    @DeleteMapping("/pickedUp/{parcelTypeName}/{serialNumber}")
    public ResponseEntity<String> pickedUp(@PathVariable("parcelTypeName") String parcelTypeName,
                                           @PathVariable("serialNumber") Integer serialNumber) {
        String result = customerService.markAsPickedUp(parcelTypeName, serialNumber);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/api/search")
    public ResponseEntity<List<Map<String, Object>>> searchCustomer(@RequestParam String name) {
        System.out.println("🔍 Searching for: " + name);
        List<Map<String, Object>> result = customerService.searchCustomerByName(name);

        if (result == null || result.isEmpty()) {
            return ResponseEntity.ok(null);
        }
        return ResponseEntity.ok(result);
    }
}
