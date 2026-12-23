package corejava.oop.inheritance.netflix;

public class NetflixMovieMain {                               //Hybrid Inheritance

public static void main(String[] args){
		 Movie m=new Movie();
         System.out.println("-----Welcome to Netflix Movies-----\n");		 
         m.setContentId(101);
		 m.setTitle("Dear Comrade");
		 m.setLanguage("Telugu");
		 m.setGenre("Romantic Action Drama");
		 m.setDuration(170);
		 m.setDirector("Bharat Kamma");
	     m.displayMovie();     	     	            
	}

}
