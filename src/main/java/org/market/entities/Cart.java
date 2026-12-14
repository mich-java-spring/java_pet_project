package market.entities;


import jakarta.persistence.*;

@Entity
@Table(name = "carts")
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cartId;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Cart(User user) {
        this.user = user;
    }

    public Cart() {

    }

    public Long getCartId() {
        return cartId;
    }
    public User getUser() {
        return user;
    }

}
