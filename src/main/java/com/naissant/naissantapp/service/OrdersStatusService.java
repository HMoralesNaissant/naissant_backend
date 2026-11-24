/**
 * Desarrollo por: Ing. Harry Morales
 * Dpto. Sistemas - Naissant 2025
 **/

package com.naissant.naissantapp.service;

import com.naissant.naissantapp.entity.OrdersStatus;
import java.util.List;


public interface OrdersStatusService {
    List<OrdersStatus>listar();
    OrdersStatus listarId(int id);
    OrdersStatus add(OrdersStatus o);
    OrdersStatus edit(OrdersStatus o);
    OrdersStatus delete(int id);
    
    List<OrdersStatus>listarByIdCompany(int id_company);
}
