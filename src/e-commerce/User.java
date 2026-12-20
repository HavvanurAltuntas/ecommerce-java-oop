/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg244101054_havvanuraltuntaş_oopcode;

import java.util.*;
/**
 *
 * @author havva
 */
public class User {
    
private String userName;
private String name;
private String surname;
private String dateOfBirth;
private String password;
private String emailAddress;
private String homeAddress;
private String workAddress;

private List<Product> productsOrdered;
private List<Product> favoriteProducts;
private List<CreditCard> creditCards;

public User(String userName, String name, String surname, String dateOfBirth, String password, String emailAddress, String homeAddress, String workAddress){
    this.userName= userName;
    this.name= name;
    this.surname= surname;
    this.dateOfBirth= dateOfBirth;
    this.password= password;
    this.emailAddress= emailAddress;
    this.homeAddress= homeAddress;
    this.workAddress= workAddress;
    
    this.productsOrdered= new ArrayList<>();
    this.favoriteProducts= new ArrayList<>();
    this.creditCards= new ArrayList<>();
}

public String getUserName(){
    return userName;
}

public String getName(){
    return name;
}

public String getSurname(){
    return surname;
}

public String getDateOfBirth(){
    return dateOfBirth;
}

public String getPassword(){
    return password;
}

public String getEmailAddress(){
    return emailAddress;
}

public String getHomeAddress(){
    return homeAddress;
}

public String getWorkAddress(){
    return workAddress;
}

public List<Product> getProductsOrdered(){
    return productsOrdered;
}

public List<Product> getFavoriteProducts(){
    return favoriteProducts;
}

public List<CreditCard> getCreditCards(){
    return creditCards;
}

public void setUserName(String userName){
    this.userName= userName;
}

public void setName(String name){
    this.name= name;
}

public void setSurname(String surname){
    this.surname= surname;
}

public void setDateOfBirth(String dateOfBirth){
    this.dateOfBirth= dateOfBirth;
}

public void setPassword(String password){
    this.password= password;
}

public void setEmailAddress(String emailAddress){
    this.emailAddress= emailAddress;
}

public void setHomeAddress(String homeAddress){
    this.homeAddress= homeAddress;
}

public void setWorkAddress(String workAddress){
    this.workAddress= workAddress;
}

public void setProdutsOrdered(List<String> productsOrdered){
    this.productsOrdered= new ArrayList<>();    
}

public void setFavoriteProducts(List<String> favoriteProducts){
    this.favoriteProducts= new ArrayList<>();    
}

public void setCreditCards(List<String> creditCards){
    this.creditCards= new ArrayList<>();    
}

public void addOrder(Product product){
    this.productsOrdered.add(product);  
    System.out.println(product.getProductName() + " ordered by" + " " + this.name + " " + this.surname);
}

public void addFavorites(Product product){
    if(!this.favoriteProducts.contains(product)){
        this.favoriteProducts.add(product); 
        System.out.println(product.getProductName() + " added to favorites by " + this.userName);
    }
    else{
        System.out.println("Already in the favorites by " + this.userName + "!");
    }
}

public void addCreditCard(CreditCard card){
    this.creditCards.add(card);
    System.out.println("A new credit card has been issued in the name of " + this.name);
}

}
