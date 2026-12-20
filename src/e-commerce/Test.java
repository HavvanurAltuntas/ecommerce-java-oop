/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg244101054_havvanuraltuntaş_oopcode;

/**
 *
 * @author havva
 */
public class Test {
    
public static void main(String[] args) {
    
User user1= new User("havvanr_altnts","Havvanur" ,"Altuntas","15/03/2007","H123!","244101054@ogr.cbu.edu.tr","Muradiye/Manisa","MCBÜ Faculty of Engineering");
User user2= new User("melisa_oz","Melisa","Oz","03/02/2003","mls456*","mlsoz@gmail.com","Muradiye/Manisa","Bosch Inc.");
User user3= new User("denz_str","Deniz","Satir","05/11/1999","DZ789+","dnzstr@gmail.com","Alanya/Antalya","PANELSAN");

CreditCard card1= new CreditCard("1234 5678 9012 3456","Havvanur Altuntas","123","01/29");    
user1.addCreditCard(card1);
CreditCard card2= new CreditCard("9876 5432 1098 7654","Melisa Oz","456","12/27");
user2.addCreditCard(card2);
CreditCard card3= new CreditCard("4567 1234 7890 0123","Deniz Satir","789","06/28");
user3.addCreditCard(card3);
System.out.println("\n");

Product laptop= new Product("Excalibur","Black","Electronic",3,2.5,"Gaming computer");
Product phone= new Product("iPhone17","Orange","Electronic",2,0.180,"Smartphone");

user1.addFavorites(phone);
user2.addFavorites(laptop);
user2.addFavorites(laptop);
user3.addFavorites(phone);
user3.addFavorites(laptop);
System.out.println("\n");

user1.addOrder(phone);
Order order1 = new Order(user1,card1,phone);
order1.processOrder(1);
System.out.println("\n");

user2.addOrder(laptop);
Order order2 = new Order(user2,card2,laptop);
order2.processOrder(1);
System.out.println("\n");

user3.addOrder(phone);
Order order3 = new Order(user3,card3,phone);
order3.processOrder(3);
System.out.println("\n");

user3.addOrder(laptop);
Order order4 = new Order(user3,card3,laptop);
order4.processOrder(1);
System.out.println("\n");

}
}

