
package market.structures;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;



public class CartRequest {

    @Min(value = 1, message = "Quantity must be greater than 0")
    @Max(value = 999, message = "Quantity is too large")
    private Integer quantity;
    private Boolean status;

    public CartRequest(Integer quantity, Boolean status) {
        this.quantity = quantity;
        this.status = status;
    }

    public CartRequest(Boolean status) {
        this.status = status;
    }

    public CartRequest(Integer quantity) {
        this.quantity = quantity;
    }

    public CartRequest() {

    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

}
