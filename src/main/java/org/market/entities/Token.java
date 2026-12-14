package market.entities;


import jakarta.persistence.*;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
@Table(name = "tokens")
public class Token {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;



    @Column(name="token", nullable = false, unique = true)
    private String token;

    @OneToOne
    @JoinColumn(name="user_id")
    private User user;

    public Token(String token, User user) {
        this.token = token;
        this.user = user;
    }

    public Token() {

    }

    public Long getId() {
        return id;
    }


    public String getToken() {
        return token;
    }

    public User getUser() {
        return user;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public void setUser(User user) {
        this.user = user;
    }

}
