/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package linkedlist;

/**
 *
 * @author USER
 */
public class Linkedlist {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        linked list=new linked();
        
         list.insertAtHead(10);
        list.insertAtHead(5);
        list.insertAtHead(35);
        list.insertAtHead(60);
        list.insertAtHead(70);

       
        list.insertAtTail(20);
        list.insertAtTail(25);
        list.insertAtTail(40);
        list.insertAtTail(45);
        list.insertAtTail(5);

        
        System.out.println("=== Initial List ===");
        list.traverseForward();   
        list.traverseBackward();  

        
        list.deleteByValue(10);
        System.out.println("\n=== After Deleting 10 ===");
        list.traverseForward();  
        list.traverseBackward();  

        
        list.deleteByValue(25);
        System.out.println("\n=== After Deleting 25 ===");
        list.traverseForward();   
        list.traverseBackward();  
    }
}

