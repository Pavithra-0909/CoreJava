package corejava.oop.encapsulation;

public class Car {
     private String model;
     private int year;
     
     public void setmodel(String model) {
    	 this.model=model;
     }
     public String getmodel() {
    	 return model;
     }
     
     public void setyear(int year) {
    	 this.year=year;
     }
     public int getyear() {
    	 return year;
     }
}
