/**
 * Desarrollo por: Ing. Harry Morales
 * Dpto. Sistemas - Naissant 2025
 **/

package com.naissant.naissantapp.service.impl;

import com.naissant.naissantapp.service.Audit;
import com.naissant.naissantapp.entity.OrdersStatus;
import com.naissant.naissantapp.service.OrdersStatusService;
import com.naissant.naissantapp.repository.OrdersStatusRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrdersStatusServiceImp implements OrdersStatusService {
    @Autowired
    private OrdersStatusRepository repository;
    
    @Override
    public List<OrdersStatus> listar() {
        return repository.findAll();
    }

    @Override
    public OrdersStatus listarId(int id) {
        return repository.findById(id).get();
    }

    @Override
    public OrdersStatus add(OrdersStatus o) {
        return repository.save(Audit.created(o));
    }

    @Override
    public OrdersStatus edit(OrdersStatus o) {
        return repository.save(Audit.updated(o));
    }
    
    @Override
    public List<OrdersStatus> listarByIdCompany(int id_company) {
        return repository.findByCompanyId_Id(id_company);
    }

    @Override
    public OrdersStatus delete(int id) {
        throw new UnsupportedOperationException("Not supported yet."); 
        //To change body of generated methods, choose Tools | Templates.
    }
}
