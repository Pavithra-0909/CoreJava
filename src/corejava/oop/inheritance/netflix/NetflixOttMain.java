package corejava.oop.inheritance.netflix;

public class NetflixOttMain {                             //Hybrid Inheritance

	public static void main(String[] args) {

	        Thriller t = new Thriller();

	        t.setTitle("Aswathama");
	        t.setLanguage("Telugu");
	        t.setDirector("Ramana Teja");
	        t.setthrillerType("Suspense Crime");

	        t.display();

	        System.out.println();

	        WebSeries w = new WebSeries();

	        w.setTitle("Dhindora");
	        w.setLanguage("Hindi");
	        w.setSeasons(2);
	        w.setPlatform("Netflix");

	        w.display();
	}

}
