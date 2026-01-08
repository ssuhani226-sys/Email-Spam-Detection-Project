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
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import javax.swing.JPopupMenu;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.DefaultListModel;//imports for sorting function



public class ManageItems {
    private JPopupMenu namePopup= new JPopupMenu();//for names suggestion
    private JList suggestionList= new JList<>();
   private JScrollPane listScrollPane = new JScrollPane(suggestionList);

    private ManageItemsUI View;
private ArrayList<Item> itemList= new ArrayList<>();//Item is stored in arraylist

   
    // constructor 
    public ManageItems(ManageItemsUI View) {
        this.View = View;
    }
 

   
        
    
    public void loadSuggestions(){
        String key= View.getsearchField().getText();//method for loading suggestions
        String[] names={
            View.getRedDressText(),//accessing the code from view
            View.getSleevesBlackDressText(),
             View.getSweatshirtText(),
            View.getSweatpantsText(),
            View.getHalterTopText(),
         View.getBlackSkirtText()
    };
    DefaultListModel model = new DefaultListModel();
    //sorting linear scan
    for (int x=0; x<names.length; x++){
    if(names[x].toLowerCase().contains(key.toLowerCase())){
    model.addElement(names[x]);
}
        }
    suggestionList.setModel(model);
    namePopup.removeAll();
        namePopup.add(listScrollPane);
    namePopup.show(
              View.getsearchField(),
              0,
              View.getsearchField()
                  .getHeight()
        );

    }

    //iNVENTORY
  private void addItemToTable(Item item){// method for inventory
        DefaultTableModel Model=(DefaultTableModel) View.getItemTable().getModel();
        Model.addRow(new Object[]{
            item.getItemId(),
            item.getItemName(),
            item.getCategory(),
            item.getPrice()
        });
    }
}

