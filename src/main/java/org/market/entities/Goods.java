package market.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "goods")
public class Goods {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long goodsId;

    @Column(name = "goods_name", nullable = false)
    private String goodsName;

    @Column(name = "price", nullable = false)
    private int price;

    public Goods() {

    }

    public Goods(Long goodsId, String goodsName, int price) {
        this.goodsId = goodsId;
        this.goodsName = goodsName;
        this.price = price;
    }

    public String getName() {
        return goodsName;
    }

    public Long getId() {
        return goodsId;
    }

    public int getPrice() {
        return price;
    }

    public void setName(String name) {
        this.goodsName = name;
    }

    public void setId(Long id) {
        this.goodsId = id;
    }

    public void setPrice(int price) {
        this.price = price;
    }

}
