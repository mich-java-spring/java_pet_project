package market.entities;


import jakarta.persistence.*;

@Entity
@Table(name = "favorites")
public class Favorite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Favorite(User user) {
        this.user = user;
    }

    public Favorite() {

    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

}
