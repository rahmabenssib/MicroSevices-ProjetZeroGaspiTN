package tn.esprit.identityservice.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.identityservice.Models.CookProfile;


public interface CookProfileRepository extends JpaRepository<CookProfile, Long> {
}