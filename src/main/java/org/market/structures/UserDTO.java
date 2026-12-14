package market.structures;

import market.entities.Cart;

public class UserDTO {

    private String name;
    private String email;


//    public UserDTO(Long id, String name, String email, Cart cart) {
//        this.id = id;
//        this.name = name;
//        this.cart = cart;
//        this.email = email;
//    }

    public UserDTO(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

//    public Cart getCart() {
//        return cart;
//    }

    public String getEmail() {
        return email;
    }

//    public Long getId() {
//        return id;
//    }


}
