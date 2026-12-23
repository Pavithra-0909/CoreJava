package corejava.oop.inheritance.netflix;

public class Movie extends Content {         //Single Inheritance

    private String director;

    public String getDirector(){
        return director;
    }

    public void setDirector(String director){
        this.director=director;
    }

    public void displayMovie() {
        System.out.println("Content ID: "+getContentId());
        System.out.println("Title: "+getTitle());
        System.out.println("Language: "+getLanguage());
        System.out.println("Genre: "+getGenre());
        System.out.println("Duration: "+getDuration());
        System.out.println("Director: "+director);
    }
}
