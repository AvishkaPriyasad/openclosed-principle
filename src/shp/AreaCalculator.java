/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shp;

/**
 *
 * @author User
 */
class AreaCalculator {
    double totalArea(Shape[]shapes){
        double total=0;
        for(Shape s:shapes){
            total+=s.area();
        }
        return total;
    }
}
