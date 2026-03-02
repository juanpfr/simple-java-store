package repository;

import model.Order;

import java.util.ArrayList;

public class OrderRepository{
    ArrayList<Order> orders = new ArrayList<>();

    public void save(Order order){
        orders.add(order);
    }

    public ArrayList<Order> findAll(){
        return orders;
    }

    public Order findById(int id){
        for(Order order : orders){
            if(order.getId() == id){
                return order;
            }
        }
        return null;
    }
}