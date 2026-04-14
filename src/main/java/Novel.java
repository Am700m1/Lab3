import java.util.ArrayList;

public class Novel extends Book{
    private String genre;

    public Novel(String title, String auteur, String ISBN, double price, int stock, ArrayList<Review> review, String genre) {
        super(title, auteur, ISBN, price, stock, review);
        this.genre = genre;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getMediaType(){
        if(isBestSeller()){
            return "Bestselling Novel";
        }else{
            return "Novel";
        }
    }
    public String allDetails() {
        return  super.toString() + "\nNovel: genre: " + genre;
    }
    public String toString() {
        return "Novel: " + getTitle();
    }
}
