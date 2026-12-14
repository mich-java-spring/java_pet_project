package market.api;

import market.service.CartService;
import market.structures.CartItemDTO;
import market.structures.CartRequest;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;



@CrossOrigin
@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;


    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public List<CartItemDTO> getCart(@RequestHeader("Authorization") String authHeader,
                                     @RequestParam(defaultValue = "asc") String order,
                                     @RequestParam(defaultValue = "name") String sort) {
        return cartService.read(authHeader, order, sort);
    }

    @PostMapping("/{goodsId}")
    public void addGoods(@RequestHeader("Authorization") String authHeader, @PathVariable Long goodsId) {
        cartService.create(authHeader, goodsId);
    }


    @PutMapping("/{goodsId}")
    public void updateGoods(@RequestHeader("Authorization") String authHeader, @PathVariable Long goodsId,
                            @Valid @RequestBody CartRequest request) {
        cartService.update(authHeader, goodsId, request);
    }



    @DeleteMapping("/{goodsId}")
    public void deleteGoods(@RequestHeader("Authorization") String authHeader, @PathVariable Long goodsId) {
        cartService.delete(authHeader, goodsId);
    }


}