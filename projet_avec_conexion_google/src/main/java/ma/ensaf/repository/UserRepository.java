package ma.ensaf.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ma.ensaf.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}

