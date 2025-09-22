package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import model.User;

public interface PageRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
