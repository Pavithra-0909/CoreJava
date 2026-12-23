package corejava.oop.inheritance.netflix;

public class HorrorMovie extends MovieType {

    public void display(){
        System.out.println("Horror Movie: "+getMovieName());
        System.out.println("Language: "+getLanguage());
    }
}
