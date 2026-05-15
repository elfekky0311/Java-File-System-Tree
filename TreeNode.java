/**
* TreeNode.java
* 
* The class TreeNode represents nodes of the tree that will store information about the file system.
* The class works in conjunction with the FileManager class to analyze the structure of a computer's file system.
* Specifically, it colelcts information from a file system and stores it into a tree.
* 
* 
* Author: Omar Elfekky
* Date: December 4th 2024
*/

import java.util.Comparator;
import java.util.Iterator;


public class TreeNode<T>{
    private TreeNode<T>parent;
    private ListNodes<TreeNode<T>> children;
    private T data;

    //Assign null or an empty list to the previously initialized variables, creating a TreeNode with no parent or data
    public TreeNode() {
        this.parent = null; //Parents' value is set to null
        this.data = null; //Datas' current value is set to null
        this.children = new ListNodes<>(); //Children is initialized as an empty list
    }
    //Create a tree node with specified parent and data.
    public TreeNode (T theData, TreeNode<T> theParent) { 
        this.children = new ListNodes<>();//Initialize children as empty list 
        this.data = theData; //Set the nodes' data
        this.parent = theParent; //Set the parents' data 
    }
    //Sets the parent of the current node to a specified parent
    public void setParent(TreeNode<T> newParent){
        this.parent = newParent;
    }
    //Returns the parent of the current node
    public TreeNode<T> getParent(){
        return this.parent;
    }
    //Adds a new child to the current node and sets the parent of the child to this node as well
    public void addChild(TreeNode<T> newChild) {
        newChild.setParent(this);
        this.children.add(newChild);
    }
    //Returns an iterator to go through this node's children in the order they are now in.
    public Iterator<TreeNode<T>> getChildren(){
        return this.children.getList();
    }
    //Returns an iterator that iterates across the children sorted according to the comparator
    public Iterator<TreeNode<T>> getChildren(Comparator<TreeNode<T>> sorter) {
        return this.children.sortedList(sorter);
    }
    //Returns the data stored in this node
    public T getData() {
        return this.data;
    }
    //Assigns the data to the specified node
    public void setData(T d) {
        this.data = d;
    }
}
