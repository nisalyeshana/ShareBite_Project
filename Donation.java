package com.sharebite.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
@Entity
public class Donation {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Size(max=100) private String foodName;
 @NotBlank @Size(max=1000) private String description;
 @NotBlank @Size(max=80) private String category;
 @Min(1) @Max(10000) private int quantity;
 @NotBlank @Size(max=40) private String unit;
 @NotBlank @Size(max=150) private String donorName;
 @NotBlank @Email @Size(max=150) private String donorEmail;
 @NotBlank @Size(max=250) private String pickupLocation;
 @NotNull private LocalDate bestBefore;
 @Enumerated(EnumType.STRING) private Status status=Status.AVAILABLE;
 private LocalDateTime createdAt=LocalDateTime.now();
 public enum Status { AVAILABLE, REQUESTED, COMPLETED, EXPIRED }
 public Long getId(){return id;} public String getFoodName(){return foodName;} public void setFoodName(String v){foodName=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public int getQuantity(){return quantity;} public void setQuantity(int v){quantity=v;}
 public String getUnit(){return unit;} public void setUnit(String v){unit=v;}
 public String getDonorName(){return donorName;} public void setDonorName(String v){donorName=v;}
 public String getDonorEmail(){return donorEmail;} public void setDonorEmail(String v){donorEmail=v;}
 public String getPickupLocation(){return pickupLocation;} public void setPickupLocation(String v){pickupLocation=v;}
 public LocalDate getBestBefore(){return bestBefore;} public void setBestBefore(LocalDate v){bestBefore=v;}
 public Status getStatus(){return status;} public void setStatus(Status v){status=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
