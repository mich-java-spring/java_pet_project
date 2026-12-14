package market.entities;


import jakarta.persistence.*;


@Entity
@Table(name = "cart_items")
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="cart_id")
    private Cart cart;

    @ManyToOne
    @JoinColumn(name="goods_id")
    private Goods goods;

    @Column(nullable = false)
    private int quantity;

    @Column(name = "status", nullable = false)
    private boolean status;

    public CartItem() {

    }

    public CartItem(Cart cart, Goods goods, int quantity, boolean status) {
        this.cart = cart;
        this.goods = goods;
        this.quantity = quantity;
        this.status = status;
    }

    public CartItem(Cart cart, Goods goods, int quantity) {
        this.cart = cart;
        this.goods = goods;
        this.quantity = quantity;
        this.status = true;
    }

    public CartItem(Cart cart, Goods goods) {
        this.cart = cart;
        this.goods = goods;
        this.quantity = 1;
        this.status = true;
    }


    public Long getId() {
        return id;
    }

    public Cart getCart() {
        return cart;
    }

    public Goods getGoods() {
        return goods;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean getStatus() {
        return status;
    }

    public void increaseQuantity() {
        quantity++;
    }

    public void decreaseQuantity() {
        quantity--;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

}
