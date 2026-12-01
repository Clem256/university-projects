package com.but3.projetJPA.repository;

import com.but3.projetJPA.beans.Customer;
import com.but3.projetJPA.beans.MyOrder;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends CrudRepository<MyOrder, Long> {
    List<MyOrder> findByCustomer(Customer customer);
}