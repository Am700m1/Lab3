import java.util.ArrayList;

public class Music extends Media{
    String artist;

    public Music(String title, String auteur, String ISBN, double price, String artist) {
        super(title, auteur, ISBN, price);
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public void listen(User user){
        user.addToPurchaseMediaList(this);
    }

    public ArrayList<Music> generalPlayList(ArrayList<Music> musicCatalog){
        ArrayList<Music> recommendedSongs = new ArrayList<>();
        for (Music music : musicCatalog) {
            if (this.getArtist().equalsIgnoreCase(music.getArtist())) {
                recommendedSongs.add(music);
            }
        }
        if(recommendedSongs.isEmpty()){
            System.out.println("Sorry, there are no similar Songs.");
        }
        return recommendedSongs;
    }

    public String getMediaType(){
        if(getPrice() >= 10){
            return "Premium Music";
        }else {
            return "Music";
        }
    }

    @Override
    public String toString() {
        return "Music: " + getTitle() + " By: " + artist;
    }
}
