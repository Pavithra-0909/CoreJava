package corejava.oop.inheritance.netflix;

public class ThrillerMovieType extends MovieType{
	    public void display(){
	        System.out.println("Thriller Movie: " + getMovieName());
	        System.out.println("Language: " + getLanguage());
	    }
}
