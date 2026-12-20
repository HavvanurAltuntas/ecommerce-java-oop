/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg244101054_havvanuraltuntaş_oopcode;

/**
 *
 * @author havva
 */
public class CreditCard {
    
private String creditCardNumber;
private String creditCardUser;
private String securityCode;
private String expirationDate;
    
public CreditCard(String creditCardNumber, String creditCardUser, String securityCode, String expirationDate){
    this.creditCardNumber= creditCardNumber;
    this.creditCardUser= creditCardUser;
    this.securityCode= securityCode;
    this.expirationDate= expirationDate;
}

public String getCreditCardNumber(){
    return creditCardNumber;
}

public String getCreditCardUser(){
    return creditCardUser;
}

public String getSecurityCode(){
    return securityCode;
}

public String getExpirationDate(){
    return expirationDate;
}

public void setCreditCardNumber(String creditCardNumber){
    this.creditCardNumber= creditCardNumber;
}

public void setCreditCardUser(String creditCardUser){
    this.creditCardUser= creditCardUser;
}

public void setSecurityCode(String securityCode){
    this.securityCode= securityCode;
}

public void setExpirationDate(String expirationDate){
    this.expirationDate= expirationDate;
}

}
