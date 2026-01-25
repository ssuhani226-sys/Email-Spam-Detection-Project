package Controller;

import Model.Item;
import javax.swing.JTable;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Queue {

    final int SIZE = 15; // queue size
    String[][] queue = new String[SIZE][15]; 
    int front = -1;
    int rear = -1;
    
    public void addItemToBill(Item item, JTable table){

        String sno = String.valueOf(rear + 2);
        String name = item.getItemName();
        String price = String.valueOf(item.getPrice());
        String category = item.getCategory();

        enqueue(sno, name, price, category, table);
    }

    public void enqueue(String sno, String name, String price, String category, JTable table) {

        if (rear == SIZE - 1) {
            JOptionPane.showMessageDialog(null, "Bill Queue Overflow");
            return;
        }

        if (front == -1) {
            front = 0;
        }

        rear++;

        queue[rear][0] = sno;
        queue[rear][1] = name;
        queue[rear][2] = category;
        queue[rear][3] = price;

        loadBillTable(table);
    }

    public void dequeue(JTable table) {

        if (front == -1) {
            JOptionPane.showMessageDialog(null, "Bill Queue Underflow");
            return;
        }

        queue[front][0] = null;
        queue[front][1] = null;
        queue[front][2] = null;
        queue[front][3] = null;

        front++;

        if (front > rear) {
            front = rear = -1;
        }

        loadBillTable(table);
    }

    public void loadBillTable(JTable table) {

        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        if (front == -1 || front > rear) {
            return;
        }

        for (int i = front; i <= rear; i++) {
            if (queue[i][0] != null) {
                model.addRow(new Object[]{
                    queue[i][0],
                    queue[i][1],
                    queue[i][2],
                    queue[i][3]
                });
            }
        }
    }
}

