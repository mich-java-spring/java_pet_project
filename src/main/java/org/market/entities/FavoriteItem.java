package market.entities;


import jakarta.persistence.*;

@Entity
@Table(name = "favorite_items")
public class FavoriteItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "favorites_id")
    private Favorite favorite;

    @ManyToOne
    @JoinColumn(name = "goods_id")
    private Goods goods;


    public FavoriteItem() {

    }

    public FavoriteItem(Favorite favorite, Goods goods) {
        this.favorite = favorite;
        this.goods = goods;
    }


    public Long getId() {
        return id;
    }

    public Favorite getFavorite() {
        return favorite;
    }

    public Goods getGoods() {
        return goods;
    }

}
