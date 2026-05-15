/**
* FileManager.java
* 
* The FileManager class represents the tree that will store the information of 
* the file objects in your file system. It is important to note that a file object is either a file, directory, 
* or folder. This class works in conjunction with the TreeNode class to analyze the structure of a computer
* filing system. It uses recursivity to build trees, as well as search for files in the tree.
* 
* Author: Omar Elfekky
* Date: December 5th 2024
*/

import java.util.ArrayList;
import java.util.Iterator;

public class FileManager {
    private TreeNode<Archive>root; 

    //Constructor builds the tree and initializes the FileManager with a root archive.
    public FileManager (String archiveName) throws FileObjectException{
        //Initialize the root archive 
        Archive rootArchive = new Archive(archiveName);
        root = new TreeNode<>(rootArchive, null); //Creates a tree node with the root archive
        //If the tree is a directory then the tree is built using recursivity
        if (rootArchive.isDirectory()) {
            buildTree(root);
        }
    }
    //Build the tree recursively starting from the given node, throw a FileObjectException if the file directory does not exist
    private void buildTree(TreeNode<Archive> node) throws FileObjectException {
        Archive archive = node.getData(); //Get the archive object for the current node
        //If the archive is not a directory then it cannot have children 
        if (!archive.isDirectory()) {
            return;
        }
        //Iterates through the file, adding them as children to the node 
        Iterator<Archive> files = archive.directoryFiles();
        while (files.hasNext()) {
            Archive childArchive = files.next();
            //Create a tree node for the child and recursively buildthe tree for the child
            TreeNode<Archive> childNode = new TreeNode<>(childArchive, node);
            node.addChild(childNode);
            buildTree(childNode);
        }
    }
    //Returns the root node for the tree
    public TreeNode<Archive> getRoot() {
        return root;
    }
    //Returns an iterator of file names with their specified type in the tree
    public Iterator<String> filesOfType(String type) {
        //Create a list storing matching files
        ArrayList<String> filesList = new ArrayList<>();
        //Recursively collect files of a specified type
        collectFilesOfType(root, type, filesList);
        return filesList.iterator();
    }
    //Recursively colelct of the previously specified type into the list provided
    private void collectFilesOfType(TreeNode<Archive> node, String type, ArrayList<String> filesList) {
        //Get the archived object for the current node
        Archive archive = node.getData();
        //If the archive is a file matching the specified type, add to the list
        if (!archive.isDirectory() && archive.getLongName().endsWith(type)) {
            filesList.add(archive.getLongName());
            return;
        }
        //Recursively check the current nodes' children
        Iterator<TreeNode<Archive>> children = node.getChildren();
        while (children.hasNext()) {
            collectFilesOfType(children.next(), type, filesList);
        }
    }
        //Finds the file in the tree by name and returns its path, start searching from the root node
        public String findFile(String name) {
            return findFileRecursive(root, name);
        }
        //Recursively search for files in the tree by name
        private String findFileRecursive(TreeNode<Archive> node, String name) {
            Archive archive = node.getData();
            //If the archive is a file and matches the specified name, return its path
            if (!archive.isDirectory() && archive.getName().equals(name)) {
                return archive.getLongName();
            }
            //Recursively check children of the current node
            Iterator<TreeNode<Archive>> children = node.getChildren();
            while (children.hasNext()) {
                String result = findFileRecursive(children.next(), name);
                //If the file is found return its path 
                if (!result.isEmpty()) {
                    return result;
                }
            }
            //Return an empty string if the file is not found
            return "";
        }
}
