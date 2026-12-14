package market.structures;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;

public class FavoriteItemDTO {

    @NotNull
    private Long goodsId;

    @NotNull
    private String goodsName;

    public FavoriteItemDTO() {

    }

    public FavoriteItemDTO(Long id, Long goodsId, String goodsName) {
        this.goodsId = goodsId;
        this.goodsName = goodsName;
    }

    public Long getGoodsId() {
        return goodsId;
    }

    public String getGoodsName() {
        return goodsName;
    }

}
