package com.mishra.restfull_api_demo.repository;

import com.mishra.restfull_api_demo.model.CloudVendor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CloudVendorRepository extends JpaRepository<CloudVendor,String> {
}
