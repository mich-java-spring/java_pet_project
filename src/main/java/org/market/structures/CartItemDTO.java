package market.structures;

public class CartItemDTO {
    private Long goodsId;
    private String goodsName;
    private int quantity;
    private boolean status;

    public CartItemDTO( Long goodsId, String goodsName, int quantity, boolean status) {
        this.goodsId = goodsId;
        this.goodsName = goodsName;
        this.quantity = quantity;
        this.status = status;
    }

    public Long getGoodsId() {
        return goodsId;
    }

    public String getGoodsName() {
        return goodsName;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean getStatus() {
        return status;
    }

}
