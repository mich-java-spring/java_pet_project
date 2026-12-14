package market.repositories;

import market.entities.Favorite;
import java.util.Optional;
import market.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    public Optional<Favorite> findByUser(User user);
}
