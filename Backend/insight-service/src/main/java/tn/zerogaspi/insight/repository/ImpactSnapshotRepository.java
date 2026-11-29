package tn.zerogaspi.insight.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.zerogaspi.insight.domain.ImpactSnapshot;

public interface ImpactSnapshotRepository extends JpaRepository<ImpactSnapshot, ImpactSnapshot.Key> {
}
