package corejava.oop.inheritance.netflix;

public class ThrillerMovie extends Movie{                     //Multi-Level Inheritance
	  private String thrillermovie; 

	    public String getthrillermovie(){
	        return thrillermovie;
	    }

	    public void setthrillermovie(String thrillermovie){
	        this.thrillermovie=thrillermovie;
	    }

	    public void displaythrillerMovie() {
	        System.out.println("Title: "+getTitle());
	        System.out.println("Director: "+getDirector());
	        System.out.println("Thriller Type: "+thrillermovie);
	    }
}
