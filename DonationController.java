package com.sharebite.controller;
import com.sharebite.model.Donation; import com.sharebite.repository.DonationRepository; import jakarta.validation.Valid;
import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import org.springframework.web.server.ResponseStatusException; import java.time.*; import java.util.*;
@RestController @RequestMapping("/api/donations")
public class DonationController {
 private final DonationRepository repo; public DonationController(DonationRepository repo){this.repo=repo;}
 @GetMapping public List<Donation> list(@RequestParam(required=false) String status,@RequestParam(required=false) String q){
  List<Donation> rows; if(status!=null&&!status.isBlank()){try{rows=repo.findByStatusOrderByCreatedAtDesc(Donation.Status.valueOf(status.toUpperCase()));}catch(Exception e){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid status");}}else{rows=repo.findAll();rows.sort((a,b)->b.getCreatedAt().compareTo(a.getCreatedAt()));}
  if(q!=null&&!q.isBlank()){String term=q.toLowerCase();rows=rows.stream().filter(d->d.getFoodName().toLowerCase().contains(term)||d.getCategory().toLowerCase().contains(term)||d.getPickupLocation().toLowerCase().contains(term)).toList();} return rows;
 }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Donation create(@Valid @RequestBody Donation d){if(d.getBestBefore().isBefore(LocalDate.now()))throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Best-before date cannot be in the past");d.setStatus(Donation.Status.AVAILABLE);return repo.save(d);}
}
