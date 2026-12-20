/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg244101054_havvanuraltuntaş_oopcode;

/**
 *
 * @author havva
 */
public class Order {
 
private User user;
private CreditCard creditCard;
private Product product;

public Order(User user, CreditCard creditCard, Product product){
    this.user= user;
    this.creditCard=creditCard;
    this.product= product;
}

public User getUser(){
    return user;
}

public CreditCard getCreditCard(){
    return creditCard;
}

public Product getProduct(){
    return product;
}

public void setUser(User user){
    this.user= user;
}

public void setCreditCard(CreditCard creditCard){
    this.creditCard= creditCard;
}

public void setProduct(Product product){
    this.product= product;
}
 
public void processOrder(int quantity){
    if(product.checkStock(quantity)){
        for (int i = 0; i < quantity; i++) {
                user.addOrder(product);
        }
        System.out.println("Order completed successfully!");
    }
    else{
        System.out.println("Failed order!");
    }
}

}
