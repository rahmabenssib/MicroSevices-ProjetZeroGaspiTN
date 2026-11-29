package tn.esprit.identityservice.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.identityservice.Models.MerchantProfile;


public interface MerchantProfileRepository extends JpaRepository<MerchantProfile, Long> {
}