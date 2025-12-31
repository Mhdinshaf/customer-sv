package edu.icet.controller;

import edu.icet.model.Customer;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@Tag(name="Customer Controller" , description = "To manage customer")
@RequestMapping("/Customer")
public class CustomerController {
    @GetMapping("/get-customer")
    public Customer getCustomer(){
        return new Customer(
                "C001",
                "Saman",
                "Walana",
                75000.00
        );

    }
}
