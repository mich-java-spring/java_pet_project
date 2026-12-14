package market.api;


import market.entities.Favorite;
import market.service.FavoriteService;
import org.springframework.web.bind.annotation.*;
import market.structures.FavoriteItemDTO;
import java.util.List;


@CrossOrigin
@RestController
@RequestMapping("/api/favorites")
public class FavoriteController {
    private final FavoriteService favoritesService;

    public FavoriteController(FavoriteService favoritesService) {
        this.favoritesService = favoritesService;
    }


    @PostMapping("/{goodsId}")
    public void addFavoriteGoods(@RequestHeader("Authorization") String authHeader, @PathVariable Long goodsId) {
        favoritesService.create(authHeader, goodsId);
    }

    @GetMapping
    public List<FavoriteItemDTO> getFavoriteGoods(@RequestHeader("Authorization") String authHeader,
                                                  @RequestParam(required = false) String name,
                                                  @RequestParam(defaultValue = "id") String sort, @RequestParam(defaultValue = "asc") String order) {
        return favoritesService.read(authHeader, name, sort, order);
    }

    @DeleteMapping("/{goodsId}")
    public void deleteFavoriteGoods(@RequestHeader("Authorization") String authHeader, @PathVariable Long goodsId) {
        favoritesService.delete(authHeader, goodsId);
    }

}
