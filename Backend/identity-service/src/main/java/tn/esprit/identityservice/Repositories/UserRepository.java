package tn.esprit.identityservice.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.identityservice.Models.User;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
}