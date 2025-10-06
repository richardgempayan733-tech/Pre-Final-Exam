/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gempayanproblem1;

/**
 *
 * @author User
 */
public class Engine {
    private int horsepower;
    private String fuelType;
    private boolean toString;
          
    // Constructor
    public Engine(int horsepower, String fuelType) {
        this.horsepower = horsepower;
        this.fuelType = fuelType;
        }
          
    // Getters
    public int getHorsepower(){
        return horsepower;
        }
          
        // Setters
         public void setFuelType(String fuelType) {
         }
          
         //toStringMethod
         @Override
         public String toString();
             return "Engine{" +
             "horsepower=" + horsepower +
             ", fuelType='" + fuelType + 
                      
        // Main method for example usage
        public static void main(String[] args) {
        Engine engine = new Engine(500, "Gasoline");
        System.out.println(engine.toString());
        System.out.println(engine.toString);
        engine.setFuelType("Diesel");
        System.out.println(engine.toString);
              
        }
                
      }

