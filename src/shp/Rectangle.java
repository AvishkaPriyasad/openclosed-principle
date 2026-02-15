/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shp;

/**
 *
 * @author User
 */
 class Rectangle implements Shape{
    
    private double width, height;
    
    public Rectangle(double w, double h){
    width = w; height =h; 
    }
    
    public double area(){
        return width * height;
    }
    
}
