package market.service;


import market.entities.Token;
import market.entities.User;
import market.repositories.TokenRepository;
import org.springframework.stereotype.Service;

@Service
public class TokenService {
    private final TokenRepository tokenRepository;

    public TokenService(TokenRepository tokenRepository) {
        this.tokenRepository = tokenRepository;
    }

    public void addTokenAtTable(String token, User user) {
        tokenRepository.save(new Token(token, user));
    }

}
