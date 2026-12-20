/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg244101054_havvanuraltuntaş_oopcode;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 *
 * @author havva
 */    
public class EcommerceGUI extends JFrame{

static class LocalProduct{
    String name;
    int stock;
    LocalProduct(String name, int stock){ 
        this.name = name; this.stock = stock;}
}

static class LocalUser{
    String name;
    ArrayList<LocalProduct> favorites= new ArrayList<>();
    ArrayList<LocalProduct> orders= new ArrayList<>();
    LocalUser(String name){ 
        this.name = name;}
}

private LocalUser activeUser;
private LocalProduct sampleProduct;

public EcommerceGUI(){
    activeUser= new LocalUser("Havvanur Altuntaş");
    sampleProduct= new LocalProduct("iPhone17", 3);

    setTitle("E-Commerce Application - GUI Test");
    setSize(450, 350);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout(10, 10));

    JPanel topPanel= new JPanel();
    topPanel.setBackground(new Color(230, 242, 255));
    JLabel lblWelcome= new JLabel("WELCOME " + activeUser.name + " | Secure Payment System");
    lblWelcome.setFont(new Font("Arial", Font.BOLD, 14));
    topPanel.add(lblWelcome);
    add(topPanel, BorderLayout.NORTH);

    JPanel centerPanel= new JPanel();
    centerPanel.setLayout(new GridLayout(4, 1, 5, 5));
    centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

    JLabel lblProduct= new JLabel("Product: " + sampleProduct.name);
    lblProduct.setFont(new Font("Arial", Font.PLAIN, 13));
        
    JLabel lblStock= new JLabel("Current stock of product: " + sampleProduct.stock);
    lblStock.setForeground(Color.BLUE);
        
    JLabel lblFavCount= new JLabel("Number of products in your favorites: 0");
    JLabel lblOrderCount= new JLabel("Number of items in your order history: 0");

    centerPanel.add(lblProduct);
    centerPanel.add(lblStock);
    centerPanel.add(lblFavCount);
    centerPanel.add(lblOrderCount);
    add(centerPanel, BorderLayout.CENTER);

    JPanel bottomPanel= new JPanel();
    bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));

    JButton btnFavorite= new JButton(" Add to Favorites ");
    JButton btnBuy= new JButton(" Buy 1 ");

    btnFavorite.addActionListener(new ActionListener(){
        
        @Override
        public void actionPerformed(ActionEvent e){
            if(!activeUser.favorites.contains(sampleProduct)){
                activeUser.favorites.add(sampleProduct);
                lblFavCount.setText("Number of products in your favorites: " + activeUser.favorites.size());
                JOptionPane.showMessageDialog(EcommerceGUI.this, sampleProduct.name + " Added to favorites");
            }
            else{
                JOptionPane.showMessageDialog(EcommerceGUI.this, "Already in the favorites!", "Warning", JOptionPane.WARNING_MESSAGE);
            }
        }
    });

    btnBuy.addActionListener(new ActionListener(){
        
        @Override
        public void actionPerformed(ActionEvent e){
            if(sampleProduct.stock > 0){
                sampleProduct.stock -= 1; 
                activeUser.orders.add(sampleProduct); 

                lblStock.setText("Current stock of product: " + sampleProduct.stock );
                lblOrderCount.setText("Number of items in your order history: " + activeUser.orders.size());
                    
                if (sampleProduct.stock== 0){
                    lblStock.setText("Sold Out!");
                    lblStock.setForeground(Color.RED);
                }
                    
                JOptionPane.showMessageDialog(EcommerceGUI.this, "Order completed successfully!");
            }
            else{
                    JOptionPane.showMessageDialog(EcommerceGUI.this, "Insufficient product!" , "Failed order!" , JOptionPane.ERROR_MESSAGE);
                }
            }
        });

    bottomPanel.add(btnFavorite);
    bottomPanel.add(btnBuy);
    add(bottomPanel, BorderLayout.SOUTH);
}

}
