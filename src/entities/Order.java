package entities;

import java.time.LocalDate;
import java.util.List;

public class Order {
    private long id = 0;
    private String status;
    private LocalDate orderDate;
    private LocalDate deliveryDate;
    private List<Product> productsList;
    private Customer customer;

//    costruttore
    public Order(String status, LocalDate orderDate, LocalDate deliveryDate, List<Product> productsList, Customer customer) {
        this.id++;
        this.status = status;
        this.orderDate = orderDate;
        this.deliveryDate = deliveryDate;
        this.productsList = productsList;
        this.customer = customer;
    }
}
