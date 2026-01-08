package Model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hrithiksingh
 */
public class Product {
    private String name;
    private int price;
    private int quantity;//for add item from dashboard
    
    public Product(String name, int price, int quantity){//constructor
        this.name=name;
        this.price=price;
        this.quantity= quantity;
       
    }
    //Accessor Methods for each 
    public String getName(){
        return name;
       
    }
    public int getPrice(){
        return price;
               
    }
    public int getQuantity(){
        return quantity;
    }
    //this is for calculation of total amount 
    public int getTotalAmount(){
        return price*quantity;}
}

