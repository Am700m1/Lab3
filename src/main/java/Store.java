import java.util.ArrayList;

public class Store {
    private ArrayList<User> users;
    private ArrayList<Media> medias;

    public Store(ArrayList<User> users, ArrayList<Media> medias){
        this.users = users;
        this.medias = medias;
    }

    public ArrayList<User> getUsers() {
        return users;
    }

    public void setUsers(ArrayList<User> users) {
        this.users = users;
    }

    public ArrayList<Media> getMedias() {
        return medias;
    }

    public void setMedias(ArrayList<Media> medias) {
        this.medias = medias;
    }

    public void addUser(User user){
        this.users.add(user);
    }

    public ArrayList<User> displayUsers(){
        return users;
    }

    public void addMedia(Media media){
        medias.add(media);
    }

    public ArrayList<Media> displayMedias(){
        return medias;
    }

    public Book SearchBook(String title){
        Book book = null;
        for(Media media: medias){
            if(media.getTitle().equalsIgnoreCase(title))
                book = (Book) media;
        }
        assert book != null;
        if(book.equals(null)) {
            System.out.println("does not exist!");
        }
        return book;
    }
}
