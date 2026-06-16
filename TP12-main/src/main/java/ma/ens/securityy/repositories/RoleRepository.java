package ma.ens.security.repositories;

import ma.ens.security.entities.Role;
import ma.ens.security.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role,Long> {

}
