package market.repositories;

import market.entities.Cart;
import market.entities.CartItem;
import java.util.List;
import java.util.Optional;
import market.entities.Goods;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    public Optional<CartItem> findByCartAndGoods(Cart cart, Goods goods);
    public List<CartItem> findByCart(Cart cart);
    public List<CartItem> findByCart(Cart cart, Sort sort);
}
