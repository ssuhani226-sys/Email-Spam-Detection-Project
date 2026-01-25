/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author hrithiksingh
 */
import java.util.ArrayList;
import Model.Item;
public class Selection {
    //method declaration which includes items from arraylist and merged list to be sorted
    public static void SelectionSortByID(ArrayList<Item>mergedItemList){
       int size= mergedItemList.size();//to know how many elements are used
       for(int step=0; step<size-1; step++){ //starts loop from first 
           int min_idx=step;//step is index for smallest id
          for(int i =step +1;i<size;i++){ //loop from first to second last
             int currentId= mergedItemList.get(i).getItemId();//element in loop
             int smallestId= mergedItemList.get(min_idx).getItemId();//smallest found element in loop
                     
              if(currentId<smallestId){
                 min_idx=i;//compares if its smallest
                 
              }
          }
       Item temp=mergedItemList.get(step);//the item stored at step is stored in temp
       mergedItemList.set(step,mergedItemList.get(min_idx));
      mergedItemList.set(min_idx, temp);//sets smallest id
    }
    
}
}
