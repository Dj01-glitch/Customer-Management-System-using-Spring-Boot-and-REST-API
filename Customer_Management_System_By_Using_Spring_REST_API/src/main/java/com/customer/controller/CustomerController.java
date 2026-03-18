package com.customer.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    // 1. Customer Registration API
    @PostMapping("/register")
    public String registerCustomer(@RequestParam String name,
                                   @RequestParam String mobile,
                                   @RequestParam String email,
                                   @RequestParam String password) {

        return "Customer Registered Successfully!\nName: " + name +
                "\nMobile: " + mobile +
                "\nEmail: " + email;
    }

    // 2. Customer Login using Mobile Number
    @PostMapping("/login")
    public String loginCustomer(@RequestParam String mobile,
                               @RequestParam String password) {

        return "Login Successful for Mobile: " + mobile;
    }

    // 3. Get All Customers
    @GetMapping("/all")
    public String getAllCustomers() {

        return "Fetching all customer details...";
    }

    // 4. Update Email using Password
    @PutMapping("/update-email")
    public String updateEmail(@RequestParam String password,
                              @RequestParam String newEmail) {

        return "Email updated successfully to: " + newEmail;
    }

    // 5. Delete Customer by ID
    @DeleteMapping("/delete/{id}")
    public String deleteCustomer(@PathVariable int id) {

        return "Customer with ID " + id + " deleted successfully.";
    }
}