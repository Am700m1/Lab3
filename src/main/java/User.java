import java.util.ArrayList;

public class User {
    private String username;
    private String email;
    private ArrayList<Media> purchaseMediaList;
    private ArrayList<Media> shoppingCart;

    public User(String username, String email, ArrayList<Media> purchaseMediaList, ArrayList<Media> shoppingCart) {
        this.username = username;
        this.email = email;
        this.purchaseMediaList = purchaseMediaList;
        this.shoppingCart = shoppingCart;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public ArrayList<Media> getPurchaseMediaList() {
        return purchaseMediaList;
    }

    public void setPurchaseMediaList(ArrayList<Media> purchaseMediaList) {
        this.purchaseMediaList = purchaseMediaList;
    }

    public void addToPurchaseMediaList(Media media){
        purchaseMediaList.add(media);
        System.out.println("Item added to your purchased list successfully!");
    }

    public ArrayList<Media> getShoppingCart() {
        if(shoppingCart.isEmpty()){
            System.out.println("Your cart is empty.");
            return shoppingCart;
        }
        System.out.println("This is your shopping list: ");
        return shoppingCart;
    }

    public void setShoppingCart(ArrayList<Media> shoppingCart) {
        this.shoppingCart = shoppingCart;
        System.out.println("Shopping cart set successfully");
    }

    public void addToCart(Media media){
        if(!shoppingCart.contains(media)){
            shoppingCart.add(media);
            System.out.println("Added successfully!");
        }else{
            System.out.println("Item is Already on your cart!");
        }
    }

    public void removeFromCart(Media media){
        if(shoppingCart.contains(media)){
            shoppingCart.remove(media);
            System.out.println("Removed successfully!");
        }else{
            System.out.println("Item does not exist in the Shopping Cart");
        }
    }

    public void checkout(){
        purchaseMediaList.addAll(shoppingCart);
        shoppingCart.clear();
        System.out.println("Checked out Successfully!");
    }

    public String toString(){
        return username + " - " + email + "\nPurchase List: " + purchaseMediaList + "\nShopping cart: " + shoppingCart;
    }
}


