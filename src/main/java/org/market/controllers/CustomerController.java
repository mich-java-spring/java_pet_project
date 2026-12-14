package market.api;

import market.entities.Token;
import market.entities.User;
import market.repositories.TokenRepository;
import market.repositories.UserRepository;
import market.service.AuthService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import market.structures.UserDTO;

@CrossOrigin
@RestController
@RequestMapping("/api/customer")
public class CustomerController {
    public final UserRepository userRepository;
    public final TokenRepository tokenRepository;

    public CustomerController(UserRepository userRepository, TokenRepository tokenRepository) {
        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
    }


    @GetMapping("/{token}")
    public @ResponseBody UserDTO getInfo(@PathVariable String token) {
        User user = tokenRepository.findByToken(token).orElseThrow().getUser();
        return new UserDTO(user.getName(), user.getEmail());
    }


    @PutMapping("/{token}")
    public @ResponseBody UserDTO changeUser(@PathVariable String token, @RequestBody UserDTO request) {
        User user = tokenRepository.findByToken(token).orElseThrow().getUser();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        userRepository.save(user);
        return new UserDTO(user.getName(), user.getEmail());
    }


//    @PostMapping
//    @DeleteMapping


}