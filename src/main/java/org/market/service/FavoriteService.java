package market.service;

import market.entities.Favorite;
import market.entities.FavoriteItem;
import market.entities.Goods;
import market.entities.User;
import market.repositories.FavoriteItemRepository;
import market.repositories.FavoriteRepository;
import market.repositories.GoodsRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import market.structures.FavoriteItemDTO;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FavoriteService {
    private final FavoriteRepository favoriteRepository;
    private final FavoriteItemRepository favoriteItemRepository;
    private final GoodsRepository goodsRepository;
    private final AuthService authService;


    public FavoriteService(FavoriteRepository favoriteRepository, FavoriteItemRepository favoriteItemRepository,
                           AuthService authService, GoodsRepository goodsRepository) {
        this.favoriteRepository = favoriteRepository;
        this.favoriteItemRepository = favoriteItemRepository;
        this.authService = authService;
        this.goodsRepository = goodsRepository;
    }


    public void create(String authHeader, Long goodsId) {
        User user = authService.identify(authHeader);
        Favorite favorite = favoriteRepository.findByUser(user).orElseThrow();
        Goods goods = goodsRepository.findById(goodsId).orElseThrow();
        if(favoriteItemRepository.findByGoodsAndFavorite(goods, favorite).isEmpty()) {
            favoriteItemRepository.save(new FavoriteItem(favorite, goods));
        }

    }


    public List<FavoriteItemDTO> read(String authHeader, String name, String sort, String order) {
        User user = authService.identify(authHeader);
        Favorite favorite = favoriteRepository.findByUser(user).orElseThrow();

        String dbField = switch(sort) {
            case "price" -> "goods.price";
            case "name" -> "goods.goodsName";
            case "id" -> "goods.goodsId";
            default -> throw new IllegalArgumentException("Wrong value of parameter");
        };

        Sort.Direction direction = Sort.Direction.fromString(order);
        Sort springSort = Sort.by(direction, dbField);

        List<FavoriteItem> favItems = favoriteItemRepository.findByFavorite(favorite, springSort);

        return favItems.stream().map(item -> new FavoriteItemDTO(item.getId(), item.getGoods().getId(), item.getGoods().getName())).collect(Collectors.toList());

    }

//    public void update() {
//
//    }

    public void delete(String authHeader, Long goodsId) {
        User user = authService.identify(authHeader);
        Favorite favorite = favoriteRepository.findByUser(user).orElseThrow();
        Goods goods = goodsRepository.findById(goodsId).orElseThrow();
        FavoriteItem favoriteItem = favoriteItemRepository.findByGoodsAndFavorite(goods, favorite).orElseThrow();
        favoriteItemRepository.delete(favoriteItem);
    }


}
