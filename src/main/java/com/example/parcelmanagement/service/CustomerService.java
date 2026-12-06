package com.example.parcelmanagement.service;


import com.example.parcelmanagement.pojo.CustomerPojo;
import com.example.parcelmanagement.pojo.CustomerResponseProjection;

import java.util.List;
import java.util.Map;

public interface CustomerService {

    public Integer createCustomerDetails(CustomerPojo customerPojo);
    public List<CustomerResponseProjection> getAllCustomerDetailsByParcelType(String parcelTypeName);
    public String markAsPickedUp(String parcelTypeName,
                                 Integer serialNumber);
    public List<Map<String, Object>> searchCustomerByName(String customerName);

}
