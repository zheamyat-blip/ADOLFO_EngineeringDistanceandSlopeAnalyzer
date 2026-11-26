/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adolfo_livecoding;

/**
 *
 * @author ADOLFO_CPE113
 */
public class EngineeringPoint {

    //Create a private attribute
    private double x;
    private double y;
    
    // Create a class constructor
    public EngineeringPoint(double x, double y) {
        this.x = x;
        this.y = y;
    }
    // Create Setters
    void setX(double x) {
        this.x = x;
    }

    void setY(double y) {
        this.y = y;
    }
    // Create Getters
    double getX() {
        return this.x;
    }

    double getY() {
        return this.y;
    }
    // Calculate the Distance
    public double calculateDistance(EngineeringPoint point) {
        double deltaX = point.getX() - this.x;
        double deltaY = point.getY() - this.y;
        return Math.sqrt(Math.pow(deltaX, 2) + Math.pow(deltaY, 2));
    }
    // Calculate the Slope
    public double calculateSlope(EngineeringPoint point) {
        double deltaX = point.getX() - this.x;
        if (deltaX == 0) {
            throw new ArithmeticException("Undifined (vertical line: x-coordinate are equal)");
        }
        double deltaY = point.getY() - this.y;
        return deltaY / deltaX;

    }
}
