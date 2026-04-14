import java.util.ArrayList;

public class Main {
    static void main() {
//      Purchased and Shopping Cart ArrayLists
        ArrayList<Media> mediaPurchased1 = new ArrayList<>(), shoppingCart1 = new ArrayList<>();
        ArrayList<Media> mediaPurchased2 = new ArrayList<>(), shoppingCart2 = new ArrayList<>();
        ArrayList<Media> mediaPurchased3 = new ArrayList<>(), shoppingCart3 = new ArrayList<>();
        ArrayList<Media> mediaPurchased4 = new ArrayList<>(), shoppingCart4 = new ArrayList<>();

//      Media
        Media media = new Media("Fear", "Am", "1234", 13.5);
        System.out.println(media);
        Media media1 = new Media("Believer", "Omar", "11223", 18.5);
        System.out.println(media);

//      Media Tests:
        System.out.println("Media Test: ");
        System.out.println(media.getTitle());
        System.out.println(media.getISBN());
        System.out.println(media.getAuteur());
        System.out.println(media.getPrice());
        System.out.println("getMediaType method: "+media.getMediaType());
        System.out.println(media);
        System.out.println("-------------");
        System.out.println(media1.getTitle());
        System.out.println(media1.getISBN());
        System.out.println(media1.getAuteur());
        System.out.println(media1.getPrice());
        System.out.println("getMediaType method: "+media1.getMediaType());
        System.out.println(media1);
        System.out.println("End of Media Tests.\n");

//      Users
        User user1 = new User("Ammar", "ammar@Alabdullah.com", mediaPurchased1, shoppingCart1);
        User user2 = new User("Ali", "Ali@Mohammed.com", mediaPurchased2, shoppingCart2);
        User user3 = new User("Saud", "Saud@Shafaie.com", mediaPurchased3, shoppingCart3);
        User user4 = new User("David", "David@usa.com", mediaPurchased4, shoppingCart4);

//      Reviews
        Review review1 = new Review("Ammar", 5, "very good");
        Review review2 = new Review("Ali", 4, "very good book");
        Review review3 = new Review("Saud", 3, "very good book");
        Review review4 = new Review("David", 2, "very good book");
        Review review5 = new Review("Ammar", 1, "very good");
        Review review6 = new Review("Ammar", 5, "very good book");
        Review review7 = new Review("Ali", 5, "Great book");
        Review review8 = new Review("Saud", 5, "very good book");
//      Review tests:
        System.out.println("\nReview Tests:");
        System.out.println(review1.getUsername());
        System.out.println(review1.getRating());
        System.out.println(review1.getComment());
        System.out.println(review1);
        System.out.println("------------");
        System.out.println(review2.getUsername());
        System.out.println(review2.getRating());
        System.out.println(review2.getComment());
        System.out.println(review2);
//      Review ArrayLists and Adding elements.
        ArrayList<Review> reviews1 = new ArrayList<>();
        ArrayList<Review> reviews2 = new ArrayList<>();
        ArrayList<Review> reviews3 = new ArrayList<>();
        ArrayList<Review> reviews4 = new ArrayList<>();
        ArrayList<Review> reviews5 = new ArrayList<>();
        ArrayList<Review> reviews6 = new ArrayList<>();

        reviews1.add(review1);
        reviews1.add(review2);

        reviews2.add(review3);
        reviews2.add(review4);

        reviews3.add(review5);
        reviews3.add(review6);

        reviews4.add(review7);
        reviews4.add(review8);

        reviews5.add(review1);
        reviews5.add(review2);

        reviews6.add(review3);
        reviews6.add(review4);

//      Books
        Book book1 = new Book("Alex in wonderland", "Tomas", "15957", 55, 20, reviews1);
        Book book2 = new Book("Simba", "Jason", "32145", 30, 30, reviews2);
//      Books Tests:
        System.out.println(book1.getTitle());
        System.out.println(book1.getAuteur());
        System.out.println("getMediaType method: "+book1.getMediaType());
        System.out.println("Average Rating: "+book1.getAverageRating());
        System.out.println(book1.getReview());
        System.out.println("Before restocking"+book1.getStock());
        book1.restock(10);
        System.out.println("After restocking"+book1.getStock());
        System.out.println(book1.isBestSeller());
        book1.purchase(user1);
        System.out.println("User1 purchased list after listening to" + book1.getTitle() + " by: " + book1.getAuteur() + " is: " + user1.getPurchaseMediaList());
        book1.purchase(user2);
        System.out.println("User2 purchased list after listening to" + book1.getTitle() + " by: " + book1.getAuteur() + " is: " + user2.getPurchaseMediaList());
        System.out.println("-----------------");
        System.out.println(book2.getTitle());
        System.out.println(book2.getAuteur());
        System.out.println("getMediaType method: "+book2.getMediaType());
        System.out.println("Average Rating: "+book2.getAverageRating());
        System.out.println(book2.getReview());
        System.out.println("Before restocking"+book2.getStock());
        book2.restock(10);
        System.out.println("After restocking"+book2.getStock());
        book2.purchase(user1);
        System.out.println("User1 purchased list after listening to" + book2.getTitle() + " by: " + book2.getAuteur() + " is: " + user1.getPurchaseMediaList());
        book1.purchase(user2);
        System.out.println("User2 purchased list after listening to" + book2.getTitle() + " by: " + book2.getAuteur() + " is: " + user2.getPurchaseMediaList());

//      Novels
        Novel novel1 = new Novel("Harry Potter", "James", "15874", 70, 100, reviews3, "sci-fi");
        Novel novel2 = new Novel("Elden Ring", "Jarod", "15151", 60, 80, reviews4, "Drama");
//      Novels Tests
        System.out.println("\nNovels Tests: ");
        System.out.println(novel1.getTitle());
        System.out.println("Genre: "+novel1.getGenre());
        System.out.println("getMediaType method: "+novel1.getMediaType());
        System.out.println("Average Rating: "+novel1.getAverageRating());
        System.out.println(novel1);
        System.out.println("-----------------");
        System.out.println(novel2.getTitle());
        System.out.println("Genre: "+novel2.getGenre());
        System.out.println("getMediaType method: "+novel2.getMediaType());
        System.out.println("Average Rating: "+novel2.getAverageRating());
        System.out.println(novel2);

//      Academic Books
        AcademicBook academicBook1 = new AcademicBook("Calculus", "Henry", "54321", 70, 100, reviews5, "Math");
        AcademicBook academicBook2 = new AcademicBook("Quantum Mechanics", "Brad", "12345", 60, 80, reviews6, "Physics");
//      Academic Books Tests
        System.out.println("\nAcademic Books Tests: ");
        System.out.println(academicBook1.getTitle());
        System.out.println(academicBook1.getSubject());
        System.out.println("getMediaType method: "+academicBook1.getMediaType());
        System.out.println("Average Rating: "+academicBook1.getAverageRating());
        System.out.println(academicBook1);
        System.out.println("-----------------");
        System.out.println(academicBook2.getTitle());
        System.out.println(academicBook2.getSubject());
        System.out.println("getMediaType method: "+academicBook2.getMediaType());
        System.out.println("Average Rating: "+academicBook2.getAverageRating());
        System.out.println(academicBook2);

//      Music
        Music music1 = new Music("Without Me", "Eminem", "11543", 15, "Eminem");
        Music music2 = new Music("The Greatest", "Sia", "22543", 8, "Sia");
//      Music Tests
        System.out.println("\nMedia Tests: ");
        System.out.println(music1.getTitle());
        System.out.println(music1.getArtist());
        System.out.println(music1.getMediaType());
        music1.listen(user1);
        System.out.println("User1 purchased list after listening to" + music1.getTitle() + " by: " + music1.getArtist() + " is: " + user1.getPurchaseMediaList());
        System.out.println("---------");
        System.out.println(music2.getTitle());
        System.out.println(music2.getArtist());
        System.out.println(music2.getMediaType());
        music2.listen(user2);
        System.out.println("User2 purchased list after listening to" + music2.getTitle() + " by: " + music2.getArtist() + " is: " + user2.getPurchaseMediaList());

//      Movies
        Movie movie1 = new Movie("The Green Mile", "Stephen King", "15687", 60, 180, "Frank Darabont");
        Movie movie2 = new Movie("The Beekeeper", "David Ayer", "15678", 60, 110, "David Ayer");
        Movie movie3 = new Movie("The Shark", "David Ayer", "14785", 60, 90, "David Ayer");

//      Movies Tests
        System.out.println("\nMovie Tests: ");
        System.out.println(movie1.getTitle());
        System.out.println(movie1.getDirector());
        System.out.println(movie1.getDuration());
        System.out.println(movie1.getMediaType());
        movie1.watch(user3);
        movie1.watch(user4);
        System.out.println("User3 purchased list after Watching " + movie1.getTitle() + " by: " + movie1.getDirector() + " is: " + user3.getPurchaseMediaList());
        System.out.println("User4 purchased list after Watching " + movie2.getTitle() + " by: " + movie2.getDirector() + " is: " + user4.getPurchaseMediaList());
        System.out.println("----------------");
        System.out.println(movie2.getTitle());
        System.out.println(movie2.getDirector());
        System.out.println(movie2.getDuration());
        System.out.println(movie2.getMediaType());
        movie2.watch(user4);
        movie2.watch(user2);
        System.out.println("User2 purchased list after Watching " + movie2.getTitle() + " by: " + movie2.getDirector() + " is: " + user2.getPurchaseMediaList());
        System.out.println("User4 purchased list after Watching " + movie2.getTitle() + " by: " + movie2.getDirector() + " is: " + user4.getPurchaseMediaList());


//      User Tests:
        System.out.println(user1.getUsername());
        System.out.println(user1.getEmail());
        System.out.println("Shopping Cart: " + user1.getShoppingCart());
        System.out.println("Media Purchase List: " + user1.getPurchaseMediaList());
        user1.addToCart(movie2);
        System.out.println("Shopping Cart after adding a movie: " + user1.getShoppingCart());
        user1.addToCart(movie1);
        System.out.println("Shopping Cart after adding a another movie: " + user1.getShoppingCart());
        System.out.println("Purchased list before checking out: " + user1.getPurchaseMediaList());
        user1.checkout();
        System.out.println("Shopping Cart after checking out: " + user1.getShoppingCart());
        System.out.println("Purchased list after checking out: " + user1.getPurchaseMediaList());

//      Store
        ArrayList<User> users = new ArrayList<>();
        users.add(user1);
        users.add(user2);
        users.add(user3);
        users.add(user4);

        ArrayList<Media> medias = new ArrayList<>();
        medias.add(book1);
        medias.add(book2);
        medias.add(novel1);
        medias.add(novel2);
        medias.add(academicBook1);
        medias.add(academicBook2);
        medias.add(music1);
        medias.add(music2);
        medias.add(movie1);
        medias.add(movie2);
        medias.add(movie3);

        ArrayList<Movie> movie5 = new ArrayList<>();
        movie5.add(movie2);
        movie5.add(movie3);
        Store store = new Store(users, medias);
        System.out.println(store.getUsers());
        System.out.println(store.getMedias());
        System.out.println("display users: " + store.displayUsers());
        System.out.println("display medias: " + store.displayMedias());
        System.out.println("Searching for a movie that exists: " + store.SearchBook("Elden Ring"));
        System.out.println("display medias: " + store.SearchBook("Calculus"));
        System.out.println(movie3.recommendSimilarMovies(movie5));
    }
}
