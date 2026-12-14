package market.service;


import io.jsonwebtoken.Claims;
import market.entities.Cart;
import market.entities.Favorite;
import market.entities.Token;
import market.repositories.CartRepository;
import market.repositories.FavoriteRepository;
import market.repositories.TokenRepository;
import market.repositories.UserRepository;
import market.structures.AuthResponse;
import market.structures.LoginRequest;
import market.structures.RegisterRequest;
import org.springframework.stereotype.Service;
import market.entities.User;


@Service
public class AuthService {
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final JwtService jwtService;
    private final TokenRepository tokenRepository;
    private final FavoriteRepository favoriteRepository;

    public AuthService(UserRepository userRepository, CartRepository cartRepository, JwtService jwtService,
                       TokenRepository tokenRepository, FavoriteRepository favoriteRepository) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.cartRepository = cartRepository;
        this.tokenRepository = tokenRepository;
        this.favoriteRepository = favoriteRepository;
    }

    public AuthResponse register(RegisterRequest request) {
        try {
            if(userRepository.findByEmail(request.getEmail()).isPresent()) {
                throw new Exception("email already exist!");
            }
        }catch (Exception ex) {
            return new AuthResponse(ex.getMessage(), ex.getMessage()); //temporary
        }

        User user = new User(request.getName(), request.getEmail(), request.getPassword());
        userRepository.save(user);
        user = userRepository.findById(user.getId()).orElseThrow();
        Cart cart = new Cart(user);
        cartRepository.save(cart);
        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        Token token = new Token(refreshToken, user);


        tokenRepository.save(token);
        userRepository.save(user);

        Favorite favorite = new Favorite(user);
        favoriteRepository.save(favorite);

        return new AuthResponse(accessToken, refreshToken);

    }

    public AuthResponse login(LoginRequest request) {
        User user;
        try {
            user = userRepository
                    .findByEmail(request.getEmail())
                    .orElseThrow(() -> {return new Exception("email not exist!");});

            if(!user.getPassword().equals(request.getPassword())) {
                throw new Exception("wrong password!");
            }
        }catch (Exception ex) {
            return new AuthResponse(ex.getMessage(), ex.getMessage()); //temporary
        }

        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);
        Token userToken = tokenRepository.findByUser(user).orElseThrow();
        userToken.setToken(refreshToken);
        tokenRepository.save(userToken);

        return new AuthResponse(accessToken, refreshToken);

    }


    public AuthResponse refresh(String refreshToken) {

        Claims claims = jwtService.extractClaims(refreshToken);
        Long userId = claims.get("id", Long.class);
        User user = userRepository.findById(userId).orElseThrow();
        String newAccessToken = jwtService.generateAccessToken(user);
        return new AuthResponse(newAccessToken, refreshToken);

    }

    public User identify(String authHeader) {

        String token = authHeader.substring(7);
        Claims claims = jwtService.extractClaims(token);
        Long userId = claims.get("id", Long.class);

        return userRepository.findById(userId).orElseThrow();
    }


}
