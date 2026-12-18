package com.sharebite.repository;
import com.sharebite.model.FoodRequest; import org.springframework.data.jpa.repository.JpaRepository;
public interface FoodRequestRepository extends JpaRepository<FoodRequest,Long>{ long countByStatus(FoodRequest.RequestStatus status); }
