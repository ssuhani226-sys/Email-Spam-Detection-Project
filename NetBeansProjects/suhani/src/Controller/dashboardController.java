/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import javax.swing.JOptionPane;
import Model.Product;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author hrithiksingh
 */
public class dashboardController{
   
    public void addProduct(String name, int price, int quantity,JTable table){
    
    
    
        if (quantity <= 0) {
            return; // basic validation
        }

        Product product = new Product(name, price, quantity);

        DefaultTableModel model = (DefaultTableModel) table.getModel();

        model.addRow(new Object[]{
            product.getName(),
            product.getPrice(),
            product.getQuantity(),
            product.getTotalAmount()
    
});
    
}}
