package com.sharebite.repository;
import com.sharebite.model.Donation; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface DonationRepository extends JpaRepository<Donation,Long>{ List<Donation> findByStatusOrderByCreatedAtDesc(Donation.Status status); long countByStatus(Donation.Status status); }
