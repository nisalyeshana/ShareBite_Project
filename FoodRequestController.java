package com.sharebite.controller;
import com.sharebite.model.*; import com.sharebite.repository.*; import jakarta.validation.Valid; import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import org.springframework.web.server.ResponseStatusException; import java.time.LocalDate;
@RestController @RequestMapping("/api/requests")
public class FoodRequestController {
 private final DonationRepository donations; private final FoodRequestRepository requests;
 public FoodRequestController(DonationRepository d,FoodRequestRepository r){donations=d;requests=r;}
 public record Payload(@NotBlank String requesterName,@NotBlank @Email String requesterEmail,String message){}
 @PostMapping("/{id}") @ResponseStatus(HttpStatus.CREATED) public FoodRequest request(@PathVariable Long id,@Valid @RequestBody Payload p){
  Donation d=donations.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Donation not found"));
  if(d.getStatus()!=Donation.Status.AVAILABLE||d.getBestBefore().isBefore(LocalDate.now()))throw new ResponseStatusException(HttpStatus.CONFLICT,"Food is no longer available");
  FoodRequest r=new FoodRequest();r.setDonation(d);r.setRequesterName(p.requesterName());r.setRequesterEmail(p.requesterEmail());r.setMessage(p.message());d.setStatus(Donation.Status.REQUESTED);donations.save(d);return requests.save(r);
 }
}
