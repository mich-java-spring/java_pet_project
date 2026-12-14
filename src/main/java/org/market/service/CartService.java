package market.service;

import market.entities.Cart;
import market.entities.CartItem;
import market.entities.Goods;
import market.entities.User;
import market.repositories.CartItemRepository;
import market.repositories.CartRepository;
import market.repositories.GoodsRepository;
import market.structures.*;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;



@Service
public class CartService {
    private final CartRepository cartRepository;
    private final AuthService authService;
    private final CartItemRepository cartItemRepository;
    private final GoodsRepository goodsRepository;

    public CartService(CartRepository cartRepository, AuthService authService,
                       CartItemRepository cartItemRepository, GoodsRepository goodsRepository) {

        this.cartRepository = cartRepository;
        this.authService = authService;
        this.cartItemRepository = cartItemRepository;
        this.goodsRepository = goodsRepository;

    }


    public void create(String authHeader, Long goodsId) {
        User user = authService.identify(authHeader);
        Cart cart = cartRepository.findByUser(user).orElseThrow();

        Goods goods = goodsRepository.findById(goodsId).orElseThrow();

        Optional<CartItem> cartItem = findCartItem(user, goods);

        if(cartItem.isEmpty()) {
            cartItemRepository.save(new CartItem(cart, goods));
        }else{

            cartItem.get().increaseQuantity();
            cartItemRepository.save(cartItem.get());
        }
    }

    public List<CartItemDTO> read(String authHeader, String order, String sort) {

        User user = authService.identify(authHeader);
        Cart cart = cartRepository.findByUser(user).orElseThrow();

        String dbField = switch(sort) {
            case "name" -> "goods.goodsName";
            case "quantity" -> "quantity";
            case "id" -> "goods.goodsId";
            case "price" -> "goods.price";
            default -> throw new IllegalArgumentException("Wrong value of parameter");
        };

        Sort.Direction direction = Sort.Direction.fromString(order);
        Sort springSort = Sort.by(direction, dbField);

        List<CartItem> cartItems = cartItemRepository.findByCart(cart, springSort);

        return cartItems.stream()
                .map(item -> new CartItemDTO(item.getGoods().getId(), item.getGoods().getName(), item.getQuantity(), item.getStatus()))
                .toList();
    }


    public void update(String authHeader, Long goodsId, CartRequest request) {

        User user = authService.identify(authHeader);
        Cart cart = cartRepository.findByUser(user).orElseThrow();

        Goods goods = goodsRepository.findById(goodsId).orElseThrow();

        Optional<CartItem> cartItem = findCartItem(user, goods);


        if(cartItem.isEmpty()) {
            cartItemRepository.save(new CartItem(cart, goods, request.getQuantity()));
        }
        else{

            if(request.getStatus() != null) {
                cartItem.orElseThrow().setStatus(request.getStatus());
            }
            if(request.getQuantity() != null) {

                cartItem.orElseThrow().setQuantity(request.getQuantity());
            }

            cartItemRepository.save(cartItem.orElseThrow());

        }



    }

    public void delete(String authHeader, Long goodsId) {

        User user = authService.identify(authHeader);

        Goods goods = goodsRepository.findById(goodsId).orElseThrow();

        CartItem cartItem = findCartItem(user, goods).orElseThrow();

        cartItemRepository.delete(cartItem);
    }





    private Optional<CartItem> findCartItem(User user, Goods goods) {

        Cart cart = cartRepository.findByUser(user).orElseThrow();

        return cartItemRepository.findByCartAndGoods(cart, goods);
    }

}
