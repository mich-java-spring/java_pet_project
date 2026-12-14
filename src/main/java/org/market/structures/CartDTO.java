package market.structures;

public class CartDTO {
    public Long id;
    public Long userId;

    public CartDTO(Long id, Long userId) {
        this.id = id;
        this.userId = userId;
    }
}
