package corejava.oop.inheritance.netflix;

public class WebSeries extends NetflixSeries {
    private String platform;

    public String getPlatform(){
        return platform;
    }

    public void setPlatform(String platform){
        this.platform=platform;
    }

    public void display(){

        System.out.println("Series: "+getTitle());
        System.out.println("Language: "+getLanguage());
        System.out.println("Seasons: "+getSeasons());
        System.out.println("Platform: "+platform);
    }
}
