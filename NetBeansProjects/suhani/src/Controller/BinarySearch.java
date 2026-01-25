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
 **/ 
  public class BinarySearch {
  
 
   public static Item searchById(ArrayList<Item> itemList, int searchId) {
        int low = 0;
        int high = itemList.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int midId = itemList.get(mid).getItemId();

            if (midId == searchId) {
                return itemList.get(mid); // found
            } else if (midId < searchId) {
                low = mid + 1; // search right
            } else {
                high = mid - 1; // search left
            }
        }

        return null; // not found
    }
}


