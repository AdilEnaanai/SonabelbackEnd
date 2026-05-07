package venus.ventes.sonabelbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import venus.ventes.sonabelbackend.model.User;

public interface UserRepository extends JpaRepository<User,Long> {
    User findByEmailAndPassword(String email, String password);
}
