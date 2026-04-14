import java.lang.reflect.Array;
import java.util.ArrayList;

public class Movie extends Media{
    private int duration;
    String director;

    public Movie(String title, String auteur, String ISBN, double price, int duration, String director) {
        super(title, auteur, ISBN, price);
        this.duration = duration;
        this.director = director;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void watch(User user){
        user.addToPurchaseMediaList(this);
    }

    public ArrayList<Movie> recommendSimilarMovies(ArrayList <Movie> movieCatalog){
        ArrayList<Movie> recommendedMovies = new ArrayList<>();
        for (Movie movie : movieCatalog) {
            if (this.getAuteur().equalsIgnoreCase(movie.getAuteur())) {
                recommendedMovies.add(movie);
            }
        }
        if (recommendedMovies.isEmpty()) {
            System.out.println("Sorry, there are no similar movies.");
        }
        return recommendedMovies;
    }

    public String getMediaType(){
        if(duration >= 120){
            return "Long Movie";
        }else {
            return "Movie";
        }
    }

    public String allDetails(){
        return super.toString() + ", duration: " + duration + ", Director: " + director;
    }
    public String toString() {
        return "Movie: " + getTitle();
    }
}
