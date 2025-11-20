package com.mishra.restfull_api_demo.controller;
import com.mishra.restfull_api_demo.model.CloudVendor;
import com.mishra.restfull_api_demo.service.CloudVendorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cloudvendor")
public class CloudVendorAPIController {

    CloudVendorService cloudVendorService;

    public CloudVendorAPIController(CloudVendorService cloudVendorService) {
        this.cloudVendorService = cloudVendorService;
    }


    //read specific cloud vendor
    @GetMapping("/{vendorId}")
    public ResponseEntity<CloudVendor> getCloudVendorDetails(@PathVariable String vendorId){
        CloudVendor vendor = cloudVendorService.getCloudVendor(vendorId);
        if (vendor == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(vendor);
    }

    //read All specific cloud vendor
    @GetMapping()
    public ResponseEntity<List<CloudVendor>> getAllCloudVendorDetails(){
        return ResponseEntity.ok(cloudVendorService.getAllCloudVendors());
    }

    @PostMapping()
    public ResponseEntity<String>  createCloudVendorDetails(@RequestBody CloudVendor cloudVendor){
        cloudVendorService.createCloudVendor(cloudVendor);
        return ResponseEntity.ok("Cloud Vendor Created successfully");
    }

    @PutMapping()
    public ResponseEntity<String> updateCloudVendorDetails(@RequestBody CloudVendor cloudVendor){
        cloudVendorService.updateCloudVendor(cloudVendor);
        return  ResponseEntity.ok("Cloud Vendor Update successfully");
    }

    @DeleteMapping("{vendorId}")
    public ResponseEntity<String> deleteCloudVendorDetails(@PathVariable("vendorId") String vendorId){
        cloudVendorService.deleteCloudVendor(vendorId);
        return ResponseEntity.ok("Cloud Vendor Deleted successfully");
    }
}




