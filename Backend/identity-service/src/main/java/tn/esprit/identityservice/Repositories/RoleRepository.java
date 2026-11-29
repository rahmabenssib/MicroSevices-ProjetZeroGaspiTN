package tn.esprit.identityservice.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.identityservice.Models.Role;
import tn.esprit.identityservice.Models.RoleName;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleName name);
}