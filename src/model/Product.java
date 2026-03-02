package model;

public class Product{
    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price){
        if(id < 0){
            throw new IllegalArgumentException("Id inválido");
        }
        this.id = id;
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Nome inválido");
        }
        this.name = name;
        if(price < 0){
            throw new IllegalArgumentException("Preço inválido");
        }
        this.price = price;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public double getPrice(){
        return price;
    }
}