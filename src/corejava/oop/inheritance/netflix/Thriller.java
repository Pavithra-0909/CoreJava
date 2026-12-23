package corejava.oop.inheritance.netflix;

public class Thriller extends NetflixMovies {

    private String thrillerType;

    public String getthrillerType() {
        return thrillerType;
    }

    public void setthrillerType(String thrillerType) {
        this.thrillerType=thrillerType;
    }

    public void display() {
        System.out.println("Movie: "+getTitle());
        System.out.println("Language: "+getLanguage());
        System.out.println("Director: "+getDirector());
        System.out.println("Action Type: "+thrillerType);
    }
}
