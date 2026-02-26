package taskmanagement.repository;

import org.springframework.data.repository.CrudRepository;
import taskmanagement.model.AppUser;

import java.util.Optional;

public interface AppUserRepository extends CrudRepository<AppUser, Integer> {
    Optional<AppUser> findAppUserByUsername(String username);
    boolean existsByUsername(String username);
}
