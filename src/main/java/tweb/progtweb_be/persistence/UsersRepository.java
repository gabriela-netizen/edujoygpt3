package tweb.progtweb_be.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Repository
public interface UsersRepository extends JpaRepository<Users, String> {
    boolean existsByUsernameAndPassword(String username, String password);

    boolean existsByUsername(String username);

    Users findByUsername(String username);

    Users findByEmail(String email);

    List<Users> findByLastSeenAfter(LocalDateTime agg);





}

