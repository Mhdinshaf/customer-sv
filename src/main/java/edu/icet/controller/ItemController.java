package edu.icet.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name="Item Controller" , description = "To manage item")
@RequestMapping("/Items")
public class ItemController {
    @GetMapping("/get-item-name")
    public String getItemName(){
        return "Mobile";
    }

    @GetMapping("/get-item-price")
    public Double getItemPrice(){
        return 7500.00;
    }
}
