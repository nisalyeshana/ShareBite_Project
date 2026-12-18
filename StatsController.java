package com.sharebite.controller;
import com.sharebite.model.*; import com.sharebite.repository.*; import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestController @RequestMapping("/api/stats") public class StatsController {
 private final DonationRepository d; private final FoodRequestRepository r; public StatsController(DonationRepository d,FoodRequestRepository r){this.d=d;this.r=r;}
 @GetMapping public Map<String,Long> stats(){return Map.of("totalDonations",d.count(),"availableDonations",d.countByStatus(Donation.Status.AVAILABLE),"foodRequests",r.count(),"pendingRequests",r.countByStatus(FoodRequest.RequestStatus.PENDING));}
}
