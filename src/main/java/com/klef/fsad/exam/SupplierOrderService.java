package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SupplierOrderService 
{
    @Autowired
    private SupplierOrderRepository repo;

    public SupplierOrder addOrder(SupplierOrder order)
    {
        return repo.save(order);
    }

    public List<SupplierOrder> getAllOrders()
    {
        return repo.findAll();
    }
}