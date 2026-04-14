import java.util.ArrayList;

public class Book extends Media {
    private int stock;
    private ArrayList <Review> review;

    public Book(String title, String auteur, String ISBN, double price, int stock, ArrayList<Review> review) {
        super(title, auteur, ISBN, price);
        this.stock = stock;
        this.review = review;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public ArrayList<Review> getReview() {
        return review;
    }

    public void setReview(ArrayList<Review> review) {
        this.review = review;
    }

    public void addReview(Review r){
        review.add(r);
    }

    public double getAverageRating(){
        int sum = 0;
        double average;
        for (Review value : review) {
            sum += value.getRating();
        }
        average = (double) sum / review.size();
        return average;
    }

    public void purchase(User user){
        user.addToPurchaseMediaList(this);
        stock--;
    }

    public boolean isBestSeller(){
        if(getAverageRating() >= 4.5){
            return true;
        }else{
            return false;
        }
    }

    public void restock(int quantity){
        stock += quantity;
        System.out.println("Restocking is done!");
    }

    public String getMediaType(){
        if(isBestSeller()){
            return "Bestselling Book";
        }else{
            return "Book";
        }
    }

    public String toString(){
        return "Book: " + getTitle();
    }

    public String allDetails() {
        return  super.toString() + "\nBook: stock = " + stock + ", review = " + review;
    }
}
