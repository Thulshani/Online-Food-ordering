package com.thulshani.dto;
import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class RestaurantDto {

    private Long id;
    private String name;
}