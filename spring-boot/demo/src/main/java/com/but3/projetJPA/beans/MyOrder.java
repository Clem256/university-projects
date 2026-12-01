package com.but3.projetJPA.beans;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "MyOrder")
public class MyOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "order_id", nullable = false)
    private Long id;


    @ManyToOne(cascade = CascadeType.DETACH)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.DETACH)
    @JoinTable(name = "T_Product_Order_Associations", joinColumns =
    @JoinColumn(name="order_id"), inverseJoinColumns = @JoinColumn(name = "product_id"))
    private List<Product> products = null;

    public MyOrder(){

    }

    public MyOrder(Customer customer){
        super();
        this.customer = customer;
        this.products = new ArrayList<Product>();
    }

    public MyOrder(Customer customer, List<Product> products){
        this.customer = customer;
        this.products = products;
    }

    public void add(Product product) {
        if (this.products == null) {
            this.products = new ArrayList<>();
        }
        this.products.add(product);
    }

}
