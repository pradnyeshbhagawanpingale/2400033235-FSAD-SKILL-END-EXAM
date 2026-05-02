package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class SupplierOrderController 
{
    @Autowired
    private SupplierOrderService service;

    // POST - Add SupplierOrder
    @PostMapping("/add")
    public SupplierOrder addOrder(@RequestBody SupplierOrder order)
    {
        return service.addOrder(order);
    }

    // GET - Get all orders
    @GetMapping("/all")
    public List<SupplierOrder> getOrders()
    {
        return service.getAllOrders();
    }
}