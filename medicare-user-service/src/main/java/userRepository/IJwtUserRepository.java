package userRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.medicareuser.model.JwtUser;

public interface IJwtUserRepository extends JpaRepository<JwtUser, Integer>
{
	@Query("select ju from JwtUser ju join fetch ju.roles r where ju.username=?1")
	Optional<JwtUser> findByUsername( String username);
}
