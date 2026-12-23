package corejava.oop.inheritance.netflix;

public class NetflixSeries extends NetflixContent{
    private int seasons;
    
    public int getSeasons(){
        return seasons;
    }

    public void setSeasons(int seasons){
        this.seasons=seasons;
    }
}
