/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg244101054_havvanuraltuntaş_oopcode;

/**
 *
 * @author havva
 */
public class Product {

private String productName;
private String productColor;
private String productCategory;
private int productStock;
private double productWeight;
private String productDescription;

public Product(String productName, String productColor, String productCategory, int productStock, double productWeight, String productDescription){
    this.productName= productName;
    this.productColor= productColor;
    this.productCategory= productCategory;
    this.productStock= productStock;
    this.productWeight= productWeight;
    this.productDescription= productDescription;
}
    
public String getProductName(){
    return productName;
}   
 
public String getProductColor(){
    return productColor;
}
    
public String getProductCategory(){
    return productCategory;
}    
    
public int getProductStock(){
    return productStock;
}   
 
public double getProductWeight(){
    return productWeight;
}
    
public String getProductDescription(){
    return productDescription;
}    
 
public void setProductName(String productName){
    this.productName= productName;
}
    
public void setProductColor(String productColor){
    this.productColor= productColor;
}

public void setProductCategory(String productCategory){
    this.productCategory= productCategory;
}

public void setProductStock(int productStock){
    this.productStock= productStock;
}

public void setProductWeight(double productWeight){
    this.productWeight= productWeight;
}

public void setProductDescription(String productDescription){
    this.productDescription= productDescription;
}
 
public boolean checkStock(int quantity) {
    if(this.productStock>= quantity) {
       this.productStock-= quantity;
       System.out.println("Remaining from " + this.productName + "= " + this.productStock);
       return true;
    }
        
    else{
       System.out.println("Insufficient product!" + " Current stock of product " + this.productName + "= " + this.productStock );
       return false;
    }
}

}
