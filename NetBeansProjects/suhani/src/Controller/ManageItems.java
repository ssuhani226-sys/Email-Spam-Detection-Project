/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author hrithiksingh
 */
package Controller;

import Model.Item;
import View.ManageItemsUI;
import javax.swing.JOptionPane;

import javax.swing.table.DefaultTableModel;

import javax.swing.DefaultListModel;//imports for sorting function
import java.util.Stack; //for stack implementation
import java.util.LinkedList;// for linked list 
import java.util.ArrayList;



public class ManageItems {
     
 
    private ManageItemsUI View;
    private ArrayList<Item> itemList= new ArrayList<>();//Item is stored in arraylist
    private Stack<Item> recentStack= new Stack<>();
   private LinkedList<Item> inventoryList = new LinkedList<>();//initialising LinkiedList

private ArrayList<Item> mergedItemList = new ArrayList<>();


    public ManageItems() {
    }
   
    // constructor 
    public ManageItems(ManageItemsUI View) {
        this.View = View;
    }
    
     public void prepareInitialData(){
        inventoryList.add(new Item(5,"Zara Red Dress","Dress",50000));
        inventoryList.add(new Item(8, "YSL Formal Dress","Dress", 7000));
        inventoryList.add(new Item(10, "Gucci Black Skirt","Dress",3500));
        inventoryList.add(new Item(4, "Off shoulder sweatshirt","Casual",4500));
        inventoryList.add(new Item(15, "Street Wear Sweatpant","Casual",6000));
        inventoryList.add(new Item(6, "Navy Blue Halter Top","Top",25000));
    }
     public LinkedList<Item> getInventoryList(){
         return inventoryList;
     }
     public void loadInventoryToTable(ManageItemsUI View) {
    DefaultTableModel model = (DefaultTableModel) View.getsortingTable().getModel();

   model.setRowCount(0);

    for (Item item : inventoryList) {
        model.addRow(new Object[]{
            item.getItemId(),
            item.getItemName(),
            item.getCategory(),
            item.getPrice()
        });
    }
}
     
     
   

private void addItemToTable(Item item) {

    DefaultTableModel model =
        (DefaultTableModel) View.getsortingTable().getModel();

    model.addRow(new Object[]{
        item.getItemId(),
        item.getItemName(),
        item.getCategory(),
        item.getPrice()
    });
}

        
   
    
   
    public void addItem(Item item){
       
        if (item.getItemName().isEmpty()){
            JOptionPane.showMessageDialog(null, "Item name cannot be empty");
            return;
        }
        
        itemList.add(item);//stores the added list in array List
        
       
        recentStack.push(item); //pushes the last added item on top
         mergeInventoryData();
                   // update merged list
   addItemToTable(item);

    }
   
public boolean isIdExists(int id){
        for(Item item: inventoryList){//access arraylist
            if(item.getItemId()==id){//checks if the id exists
                return true;
            }
        }
        for(Item item: itemList ){
            if(item.getItemId()==id){
                return true;
            }
        }
        return false;
    //Id not found
    }
   

    //constructor for update item button
    public void updateItem(int id, String name, String category, double price){
       boolean updated = false;
        
          for (Item item : itemList) {
        if (item.getItemId() == id) {
            item.setItemName(name);
            item.setCategory(category);
            item.setPrice(price);
            updated = true;
            break;
        }
    }//updates added item
          for (Item item : inventoryList) {
        if (item.getItemId() == id) {
            item.setItemName(name);
            item.setCategory(category);
            item.setPrice(price);
            updated = true;
            break;
        }
    }//updates initial inventory item
        
    mergeInventoryData();
    reloadTable();
        if (updated) {
        JOptionPane.showMessageDialog(null, "Item is Updated Successfully!");
    } else {
        JOptionPane.showMessageDialog(null, "Item ID not found.");
    }
    }
    
        
        
       
  
        
        

    public void deleteItem(int id, String name){
         boolean deleted = false;//deletes the item with id, name
        for (int i = 0; i < itemList.size(); i++) {
        if (itemList.get(i).getItemId() == id) {
            itemList.remove(i);
            deleted = true;
            break;
        }//deletes added item
    }//delete from initial inventory
      for (int i = 0; i < inventoryList.size(); i++) {
        if (inventoryList.get(i).getItemId() == id) {
            inventoryList.remove(i);
            deleted = true;
            break;
        }
    }  
     mergeInventoryData();//deletes data from merge inventory data
    reloadTable();// to reload data
      if (deleted) {
        JOptionPane.showMessageDialog(null, "Item Deleted Successfully");
    } else {
        JOptionPane.showMessageDialog(null, "Item not found");
    }
}
           
    private void reloadTable() {
    DefaultTableModel model =
        (DefaultTableModel) View.getsortingTable().getModel();

    model.setRowCount(0);

    for (Item item : mergedItemList) {
        model.addRow(new Object[]{
            item.getItemId(),
            item.getItemName(),
            item.getCategory(),
            item.getPrice()
        });
    }
}

    public int getTotalItems(){
        return itemList.size();//stores total item
    }
    
    public String getRecentlyAddedItem(){
        if(itemList.isEmpty()){
            return "No Items were recenlty added.";
           
        }
       Item item= recentStack.peek(); //peek shows the LAST ADDED ITEM at first
       return item.getItemName()+"for"+" Rs. "+item.getPrice();
        //returns to the recently added item with price
    }
  public void mergeInventoryData(){
      mergedItemList.clear();
      mergedItemList.addAll(inventoryList);
      mergedItemList.addAll(itemList);
  }
  public ArrayList<Item> getMergedItemList() {
    return mergedItemList;
}//getter
//Binary Search
    public void searchItemById(int searchId){
      
    mergeInventoryData(); 

     Item found = null;

    for (Item item : mergedItemList) {
        if (item.getItemId() == searchId) {
            found = item;
            break;
        }
    }

    if (found != null) {
        JOptionPane.showMessageDialog(null,
            "ID: " + found.getItemId() +
            " || Name: " + found.getItemName() +
            " || Category: " + found.getCategory() +
            " || Price: Rs " + found.getPrice());
    } else {
        JOptionPane.showMessageDialog(null, "Item not found");
    }}
    
    //Linear search
    public int searchByName(DefaultTableModel model,String itemName){
        String search=itemName.trim();
        for(int i=0;i<model.getRowCount();i++){
            Object value= model.getValueAt(i,1);
            if(value!=null&&value.toString().equalsIgnoreCase(itemName)){
                return i;
            }
        }
        return -1;
    }
    
    public void sortByID() {
    mergeInventoryData();                       //  merge initial + added items
    Selection.SelectionSortByID(mergedItemList);//  sort by ID

    // Step 3: reload table
    DefaultTableModel model = (DefaultTableModel) View.getsortingTable().getModel();
    model.setRowCount(0); // clear old rows
    for(Item item : mergedItemList){
        model.addRow(new Object[]{
            item.getItemId(),
            item.getItemName(),
            item.getCategory(),
            item.getPrice()
        });
    }
}

public void sortByPriceLowToHigh() {
    mergeInventoryData();
    Insertion.InsertionSortByPrice(mergedItemList);
    DefaultTableModel model = (DefaultTableModel) View.getsortingTable().getModel();
    model.setRowCount(0); // clear old rows
    for(Item item : mergedItemList){
        model.addRow(new Object[]{
            item.getItemId(),
            item.getItemName(),
            item.getCategory(),
            item.getPrice()
        });
    }
}

public void sortByPriceHighToLow() {
    mergeInventoryData();
    Insertion.InsertionSortByHighToLow(mergedItemList);
    DefaultTableModel model = (DefaultTableModel) View.getsortingTable().getModel();
    model.setRowCount(0); // clear old rows
    for(Item item : mergedItemList){
        model.addRow(new Object[]{
            item.getItemId(),
            item.getItemName(),
            item.getCategory(),
            item.getPrice()
        });
    }
}

    
   

    // update table with sorted items
   
    
    
    
     
}


