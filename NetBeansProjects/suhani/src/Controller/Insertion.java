/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import Model.Item;
import java.util.ArrayList;

/**
 *
 * @author hrithiksingh
 */
public class Insertion {
    public static void InsertionSortByPrice(ArrayList<Item>mergedItemList){
        int size= mergedItemList.size();
        for(int step=1;step<mergedItemList.size();step++){
            Item key= mergedItemList.get(step);
           double keyPrice= key.getPrice();
          
           
           int s=step-1;//comparison with key
              while(s>=0 && keyPrice<mergedItemList.get(s).getPrice()){
                  mergedItemList.set(s+1, mergedItemList.get(s));
                  s--; //moves items that are greater than key price
              } 
              mergedItemList.set(s+1,key);
        }}
        public static void InsertionSortByHighToLow(ArrayList<Item>mergedItemList){
        for (int step=1; step<mergedItemList.size();step++){
            Item key= mergedItemList.get(step);//compares with the key value
            double keyPrice= key.getPrice();
            
            int s=step-1; //shifts price greater than key price
                    while(s>=0 && keyPrice>mergedItemList.get(s).getPrice()){
                        mergedItemList.set(s+1, mergedItemList.get(s));
                        s--;
                    }
                    mergedItemList.set(s+1,key);
        }
        }
    
}
