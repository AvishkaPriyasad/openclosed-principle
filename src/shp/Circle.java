/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shp;

/**
 *
 * @author User
 */
class Circle implements Shape{
    private double radius;
    
    public Circle (double r){
        radius = r;
    }
    
    public double area(){
        return Math.PI * radius * radius;
    }
}
