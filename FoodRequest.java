package com.sharebite.model;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.time.*;
@Entity @Table(name="food_requests")
public class FoodRequest {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Donation donation;
 @NotBlank private String requesterName; @NotBlank @Email private String requesterEmail;
 @Size(max=500) private String message; private LocalDateTime requestedAt=LocalDateTime.now();
 @Enumerated(EnumType.STRING) private RequestStatus status=RequestStatus.PENDING;
 public enum RequestStatus { PENDING, APPROVED, REJECTED, COLLECTED }
 public Long getId(){return id;} public Donation getDonation(){return donation;} public void setDonation(Donation v){donation=v;}
 public String getRequesterName(){return requesterName;} public void setRequesterName(String v){requesterName=v;}
 public String getRequesterEmail(){return requesterEmail;} public void setRequesterEmail(String v){requesterEmail=v;}
 public String getMessage(){return message;} public void setMessage(String v){message=v;}
 public LocalDateTime getRequestedAt(){return requestedAt;} public RequestStatus getStatus(){return status;}
}
