package market.repositories;

import market.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import market.entities.Cart;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    public Optional<Cart> findByUser(User user);
}
