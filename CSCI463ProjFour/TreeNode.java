/**
Author: Heath Holuska
Class: Data Structure and Algorithm Design
Assignment: Project 4
Date: 07/08/2025
 */
public class TreeNode<E extends Comparable<E>>
{
    E data;
    TreeNode<E> parent;
    TreeNode<E> left;
    TreeNode<E> right;
    
    /**
     * constructor constructs a tree node with every field as null
     */
    public TreeNode()
    {
        this.data = null;
        this.parent = null;
        this.left = null;
        this.right = null;
        
    }
    
    /**
     * constructor constructs a tree node with all node reference null to hold given data
     * @param data The given data of type E
     */
    public TreeNode(E data)
    {
        this.data = data;
        this.parent = null;
        this.left = null;
        this.right = null;
    }
    
    /**
     * set this node's data as given data
     * @param data The given data of type E
     */
    public void setData(E data)
    {
        this.data = data;
    }
    
    /**
     * get this node's data
     * @return the node's data of type E
     */
    public E getData()
    {
        return data;
    }
    
    /**
     * set this node's parent node as given node
     * @param parent The given node 
     */
    public void setParent(TreeNode<E> parent)
    {
        this.parent = parent;
    }
    
    /**
     * get this node's parent node
     * @return the node's parent node
     */
    public TreeNode<E> getParent()
    {
        return parent;
    }
    
    /**
     * set this node's left child node as the given node
     * @param left The given node 
     */
    public void setLeft(TreeNode<E> left)
    {
        this.left = left;
        if (left != null) {
            left.setParent(this);
        }
    }
    
    /**
     * get this node's left child node
     * @return the node's left child node
     */
    public TreeNode<E> getLeft()
    {
        return left;
    }
    
    /**
     * set this node's right child node as given node
     * @param right The given node 
     */
    public void setRight(TreeNode<E> right)
    {
        this.right = right;
        if (right != null) {
            right.setParent(this);
        }
    }
    
    /**
     * get this node's right child node
     * @return the node's right child node
     */
    public TreeNode<E> getRight()
    {
        return right;
    }
    
    /**
     * check if this node is the left child of its parent
     * @return true if this node is the left child of its parent; false otherwise.
     * If this node is root, i.e. it has no parent, it also return false
     */
    public boolean isLeftChild(){
        if(parent == null) return false;
        return this == parent.left;
    }
    
    /**
     * check if this node is the right child of its parent
     * @return true if this node is the right child of its parent; false otherwise.
     * If this node is root, i.e. it has no parent, it also return false
     */
    public boolean isRightChild(){
       if(parent == null) return false;
       return this == parent.right;
    }
    
    /**
     * check if this node is a leaf
     * @return true if this node is a leaf; false otherwise.
     */
    public boolean isLeaf(){
       return left == null && right == null;
    }
    
    /**
     * check if this node is a root
     * @return true if this node is a root; false otherwise.
     */
    public boolean isRoot(){
       return parent == null;
    }
}
