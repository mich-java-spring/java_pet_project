package market.repositories;

import java.util.Optional;

import market.entities.Favorite;
import market.entities.FavoriteItem;
import market.entities.Goods;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FavoriteItemRepository extends JpaRepository<FavoriteItem, Long> {
    public Optional<FavoriteItem> findByGoodsAndFavorite(Goods goods, Favorite favorite);
    public List<FavoriteItem> findByFavorite(Favorite favorite, Sort sort);
}
