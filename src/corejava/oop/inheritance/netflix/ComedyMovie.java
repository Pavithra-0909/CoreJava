package corejava.oop.inheritance.netflix;

public class ComedyMovie extends MovieType{

    public void display(){
        System.out.println("Comedy Movie: "+getMovieName());
        System.out.println("Language: "+getLanguage());
    }
}
