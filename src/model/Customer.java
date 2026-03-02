package model;

public class Customer{
    private int id;
    private String name;

    public Customer(int id, String name){
        if(id < 0){
            throw new IllegalArgumentException("Id inválido.");
        }
        this.id = id;
        if( name == null || name.isBlank()){
            throw new IllegalArgumentException("Nome inválido");
        }
        this.name = name;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }
}
