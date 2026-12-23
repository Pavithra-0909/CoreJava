package corejava.oop.inheritance.netflix;

public class MovieTypeMain {                                         //Hierarcial Inheritance
	 public static void main(String[] args) {

		    ThrillerMovieType tm= new ThrillerMovieType();

	        tm.setMovieName("Rakshashudu");
	        tm.setLanguage("Telugu");
	        System.out.println();
	        
	        HorrorMovie h=new HorrorMovie();

	        h.setMovieName("Kanchana");
	        h.setLanguage("Telugu");
	        h.display();

	        ComedyMovie c=new ComedyMovie();

	        c.setMovieName("Jathi Ratnalu");
	        c.setLanguage("Telugu");
	        c.display();
	        System.out.println();	      
	    }
}
